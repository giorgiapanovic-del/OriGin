package com.betacom.origin.services.implementations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.betacom.origin.DTO.input.OrdersReq;
import com.betacom.origin.DTO.output.OrderItemsRes;
import com.betacom.origin.DTO.output.OrdersRes;
import com.betacom.origin.mapper.OrdersMap;
import com.betacom.origin.models.Addresses;
import com.betacom.origin.models.CartItems;
import com.betacom.origin.models.Carts;
import com.betacom.origin.models.CustomGinBotanical;
import com.betacom.origin.models.OrderItemBotanicals;
import com.betacom.origin.models.OrderItems;
import com.betacom.origin.models.Orders;
import com.betacom.origin.models.Payments;
import com.betacom.origin.models.Products;
import com.betacom.origin.models.User;
import com.betacom.origin.repositories.IAddressesRepository;
import com.betacom.origin.repositories.ICartItemsRepository;
import com.betacom.origin.repositories.ICartsRepository;
import com.betacom.origin.repositories.ICustomGinBotanicalRepository;
import com.betacom.origin.repositories.IOrderItemBotanicalsRepository;
import com.betacom.origin.repositories.IOrderItemsRepository;
import com.betacom.origin.repositories.IOrdersRepository;
import com.betacom.origin.repositories.IPaymentsRepository;
import com.betacom.origin.repositories.IProductsRepository;
import com.betacom.origin.repositories.IUserRepository;
import com.betacom.origin.services.interfaces.IOrdersService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrdersImpl implements IOrdersService {

    private final IOrdersRepository ordersR;
    private final IOrderItemsRepository orderItemsR;
    private final IOrderItemBotanicalsRepository orderItemBotanicalsR;
    private final ICartsRepository cartsR;
    private final ICartItemsRepository cartItemsR;
    private final IUserRepository userR;
    private final IAddressesRepository addressesR;
    private final IProductsRepository productsR;
    private final ICustomGinBotanicalRepository customGinBotanicalR;
    private final IPaymentsRepository paymentsR;

    @Transactional
    @Override
    public OrdersRes checkoutFromCart(OrdersReq req) throws Exception {
        log.debug("checkoutFromCart {}", req);

        User user = userR.findById(req.getUserId())
                .orElseThrow(() -> new Exception("User not found"));

        Addresses shippingAddress = addressesR.findById(req.getShippingAddressId())
                .orElseThrow(() -> new Exception("Shipping address not found"));

        Carts cart = cartsR.findByUser_Id(user.getId())
                .orElseThrow(() -> new Exception("Cart not found"));

        List<CartItems> cartItems = cartItemsR.findAllByCart_Id(cart.getId());
        if (cartItems.isEmpty()) {
            throw new Exception("Cannot checkout an empty cart");
        }

        BigDecimal shippingCost = req.getShippingCost() != null ? req.getShippingCost() : BigDecimal.ZERO;

        Orders order = new Orders();
        order.setUser(user);
        order.setShippingAddress(shippingAddress);
        order.setOrderNumber(generateOrderNumber());
        order.setStatus("PENDING");
        order.setNotes(req.getNotes());
        order.setShippingCost(shippingCost);
        order.setTotalAmount(BigDecimal.ZERO);
        order = ordersR.save(order);

        BigDecimal itemsTotal = BigDecimal.ZERO;
        List<OrderItemsRes> savedItemsRes = new ArrayList<>();

        for (CartItems ci : cartItems) {
            OrderItems oi = new OrderItems();
            oi.setOrder(order);
            oi.setQuantity(ci.getQuantity());
            oi.setUnitPrice(ci.getUnitPrice());

            BigDecimal subtotal = ci.getUnitPrice().multiply(BigDecimal.valueOf(ci.getQuantity()));
            oi.setSubtotal(subtotal);
            itemsTotal = itemsTotal.add(subtotal);

            List<OrderItemBotanicals> savedBotanicals = new ArrayList<>();

            if (ci.getProduct() != null) {
                Products product = ci.getProduct();
                if (Boolean.FALSE.equals(product.getIsActive())) {
                    throw new Exception("Product " + product.getName() + " is no longer active");
                }
                if (product.getStockQuantity() != null && product.getStockQuantity() < ci.getQuantity()) {
                    throw new Exception("Insufficient stock for product: " + product.getName());
                }

                // Aggiorna stock prodotto
                if (product.getStockQuantity() != null) {
                    product.setStockQuantity(product.getStockQuantity() - ci.getQuantity());
                    productsR.save(product);
                }

                oi.setProduct(product);
                oi.setItemType("PRODUCT");
                oi.setItemNameSnapshot(product.getName());
                oi = orderItemsR.save(oi);

            } else if (ci.getCustomGin() != null) {
                oi.setCustomGin(ci.getCustomGin());
                oi.setItemType("CUSTOM_GIN");
                oi.setItemNameSnapshot(ci.getCustomGin().getName());
                oi = orderItemsR.save(oi);

                // Copia snapshot delle botaniche del custom gin
                List<CustomGinBotanical> ginBotanicals = customGinBotanicalR
                        .findAllByCustomGin_Id(ci.getCustomGin().getId());

                for (CustomGinBotanical cgb : ginBotanicals) {
                    OrderItemBotanicals oib = new OrderItemBotanicals();
                    oib.setOrderItem(oi);
                    oib.setBotanical(cgb.getBotanical());
                    oib.setBotanicalNameSnapshot(cgb.getBotanical() != null ? cgb.getBotanical().getName() : null);
                    oib.setExtraPriceSnapshot(
                            cgb.getExtraPriceSnapshot() != null ? cgb.getExtraPriceSnapshot().longValue() : 0L);
                    oib.setIntensity(cgb.getIntensity() != null ? cgb.getIntensity() : 1);
                    savedBotanicals.add(orderItemBotanicalsR.save(oib));
                }
            }

            savedItemsRes.add(OrdersMap.buildOrderItemsRes(oi, savedBotanicals));
        }

        order.setTotalAmount(itemsTotal.add(shippingCost));
        order = ordersR.save(order);

        // Svuota il carrello dopo il checkout
        cartItemsR.deleteAllByCart_Id(cart.getId());

        return OrdersMap.buildOrdersRes(order, savedItemsRes, null);
    }

    @Override
    public OrdersRes getById(Integer id) throws Exception {
        log.debug("getById {}", id);
        Orders order = ordersR.findById(id)
                .orElseThrow(() -> new Exception("Order not found"));
        return buildFullOrderRes(order);
    }

    @Override
    public OrdersRes getByOrderNumber(String orderNumber) throws Exception {
        log.debug("getByOrderNumber {}", orderNumber);
        Orders order = ordersR.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new Exception("Order not found"));
        return buildFullOrderRes(order);
    }

    @Override
    public List<OrdersRes> listByUser(Integer userId) {
        log.debug("listByUser {}", userId);
        return ordersR.findAllByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(this::buildFullOrderRes)
                .toList();
    }

    @Override
    public List<OrdersRes> listAll() {
        log.debug("listAll");
        return ordersR.findAll().stream()
                .map(this::buildFullOrderRes)
                .toList();
    }

    @Transactional
    @Override
    public void updateStatus(OrdersReq req) throws Exception {
        log.debug("updateStatus {}", req);
        if (req.getId() == null) {
            throw new Exception("Order ID is required");
        }
        if (req.getStatus() == null || req.getStatus().isBlank()) {
            throw new Exception("Status is required");
        }

        Orders order = ordersR.findById(req.getId())
                .orElseThrow(() -> new Exception("Order not found"));

        order.setStatus(req.getStatus().toUpperCase());
        if (req.getNotes() != null) {
            order.setNotes(req.getNotes());
        }
        ordersR.save(order);
    }

    private OrdersRes buildFullOrderRes(Orders order) {
        List<OrderItems> items = orderItemsR.findAllByOrderId(order.getId());
        List<OrderItemsRes> itemsRes = items.stream()
                .map(oi -> {
                    List<OrderItemBotanicals> botanicals = orderItemBotanicalsR.findAllByOrderItemId(oi.getId());
                    return OrdersMap.buildOrderItemsRes(oi, botanicals);
                })
                .toList();

        Payments payment = paymentsR.findByOrderId(order.getId()).orElse(null);
        return OrdersMap.buildOrdersRes(order, itemsRes, payment);
    }

    private String generateOrderNumber() {
        String datePart = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String randomPart = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return "ORD-" + datePart + "-" + randomPart;
    }
}