package com.betacom.origin.services.implementations;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.betacom.origin.DTO.input.CartItemsReq;
import com.betacom.origin.DTO.output.CartsRes;
import com.betacom.origin.mapper.CartsMap;
import com.betacom.origin.models.CartItems;
import com.betacom.origin.models.Carts;
import com.betacom.origin.models.CustomGin;
import com.betacom.origin.models.CustomGinBotanical;
import com.betacom.origin.models.Products;
import com.betacom.origin.models.User;
import com.betacom.origin.repositories.ICartItemsRepository;
import com.betacom.origin.repositories.ICartsRepository;
import com.betacom.origin.repositories.ICustomGinBotanicalRepository;
import com.betacom.origin.repositories.ICustomGinRepository;
import com.betacom.origin.repositories.IProductsRepository;
import com.betacom.origin.repositories.IUserRepository;
import com.betacom.origin.services.interfaces.ICartsService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CartsImpl implements ICartsService {

    private static final BigDecimal CUSTOM_GIN_BASE_PRICE = new BigDecimal("35.00");

    private final ICartsRepository cartR;
    private final ICartItemsRepository cartItemR;
    private final IUserRepository userR;
    private final IProductsRepository prodR;
    private final ICustomGinRepository customGinR;
    private final ICustomGinBotanicalRepository customGinBotR;

    @Transactional
    @Override
    public CartsRes getByUserId(Integer userId) throws Exception {
        log.debug("getByUserId {}", userId);
        Carts cart = getOrCreateCart(userId);
        List<CartItems> items = cartItemR.findAllByCart_Id(cart.getId());
        return CartsMap.buildCartsRes(cart, items);
    }

    @Transactional
    @Override
    public void addItem(CartItemsReq req) throws Exception {
        log.debug("addItem {}", req);

        boolean hasProduct = req.getProductId() != null;
        boolean hasCustomGin = req.getCustomGinId() != null;

        if (hasProduct == hasCustomGin) {
            throw new Exception("Specify either productId or customGinId (not both or neither)");
        }

        Carts cart = getOrCreateCart(req.getUserId());

        if (hasProduct) {
            Products product = prodR.findById(req.getProductId())
                    .orElseThrow(() -> new Exception("Product not found"));
            if (Boolean.FALSE.equals(product.getIsActive())) {
                throw new Exception("Product is not active");
            }

            Optional<CartItems> existing = cartItemR.findByCart_IdAndProduct_Id(cart.getId(), product.getId());
            if (existing.isPresent()) {
                CartItems item = existing.get();
                int newQty = item.getQuantity() + req.getQuantity();
                if (product.getStockQuantity() != null && newQty > product.getStockQuantity()) {
                    throw new Exception("Insufficient stock available");
                }
                item.setQuantity(newQty);
                item.setUnitPrice(product.getPrice());
                cartItemR.save(item);
            } else {
                if (product.getStockQuantity() != null && req.getQuantity() > product.getStockQuantity()) {
                    throw new Exception("Insufficient stock available");
                }
                CartItems item = new CartItems();
                item.setCart(cart);
                item.setProduct(product);
                item.setQuantity(req.getQuantity());
                item.setUnitPrice(product.getPrice());
                cartItemR.save(item);
            }
        } else {
            CustomGin customGin = customGinR.findById(req.getCustomGinId())
                    .orElseThrow(() -> new Exception("Custom gin not found"));

            BigDecimal unitPrice = calculateCustomGinPrice(customGin.getId());

            Optional<CartItems> existing = cartItemR.findByCart_IdAndCustomGin_Id(cart.getId(), customGin.getId());
            if (existing.isPresent()) {
                CartItems item = existing.get();
                item.setQuantity(item.getQuantity() + req.getQuantity());
                item.setUnitPrice(unitPrice);
                cartItemR.save(item);
            } else {
                CartItems item = new CartItems();
                item.setCart(cart);
                item.setCustomGin(customGin);
                item.setQuantity(req.getQuantity());
                item.setUnitPrice(unitPrice);
                cartItemR.save(item);
            }
        }
    }

    @Transactional
    @Override
    public void updateItemQuantity(CartItemsReq req) throws Exception {
        log.debug("updateItemQuantity {}", req);
        CartItems item = cartItemR.findById(req.getId())
                .orElseThrow(() -> new Exception("Cart item not found"));

        if (item.getProduct() != null && item.getProduct().getStockQuantity() != null
                && req.getQuantity() > item.getProduct().getStockQuantity()) {
            throw new Exception("Insufficient stock available");
        }

        item.setQuantity(req.getQuantity());
        cartItemR.save(item);
    }

    @Transactional
    @Override
    public void removeItem(Integer cartItemId) throws Exception {
        log.debug("removeItem {}", cartItemId);
        if (!cartItemR.existsById(cartItemId)) {
            throw new Exception("Cart item not found");
        }
        cartItemR.deleteById(cartItemId);
    }

    @Transactional
    @Override
    public void clearCart(Integer userId) throws Exception {
        log.debug("clearCart {}", userId);
        Carts cart = cartR.findByUser_Id(userId)
                .orElseThrow(() -> new Exception("Cart not found"));
        cartItemR.deleteAllByCart_Id(cart.getId());
    }

    private Carts getOrCreateCart(Integer userId) throws Exception {
        Optional<Carts> optCart = cartR.findByUser_Id(userId);
        if (optCart.isPresent()) {
            return optCart.get();
        }
        User user = userR.findById(userId)
                .orElseThrow(() -> new Exception("User not found"));
        Carts newCart = new Carts();
        newCart.setUser(user);
        return cartR.save(newCart);
    }

    private BigDecimal calculateCustomGinPrice(Integer customGinId) {
        List<CustomGinBotanical> associations = customGinBotR.findAllByCustomGin_Id(customGinId);
        BigDecimal botanicalsExtra = associations.stream()
                .map(cgb -> cgb.getExtraPriceSnapshot() != null ? cgb.getExtraPriceSnapshot() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return CUSTOM_GIN_BASE_PRICE.add(botanicalsExtra);
    }
}