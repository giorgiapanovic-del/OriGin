package com.betacom.origin.orders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.betacom.origin.DTO.input.CartItemsReq;
import com.betacom.origin.DTO.input.OrdersReq;
import com.betacom.origin.DTO.output.OrdersRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(roles = "ADMIN")
public class OrdersControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	private static String createdOrderNumber;

	@Test
	@Order(1)
	public void checkoutOrderTest() throws Exception {
		log.debug("checkoutOrderTest");

		// Popoliamo il carrello dell'utente 1 prima del checkout
		CartItemsReq cartReq = new CartItemsReq();
		cartReq.setUserId(1);
		cartReq.setProductId(1);
		cartReq.setQuantity(2);

		mockMvc.perform(post("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(cartReq)))
				.andExpect(status().isCreated());

		OrdersReq req = new OrdersReq();
		req.setUserId(1);
		req.setShippingAddressId(1);
		req.setShippingCost(new BigDecimal("5.00"));
		req.setNotes("Consegna al piano terra");

		MvcResult result = mockMvc.perform(post("/api/orders/checkout")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		OrdersRes res = objectMapper.readValue(json, OrdersRes.class);
		createdOrderNumber = res.getOrderNumber();
		log.debug("Order created: {}", res);
	}

	@Test
	@Order(2)
	public void checkoutOrderTestError() throws Exception {
		log.debug("checkoutOrderTestError");
		OrdersReq req = new OrdersReq(); // Mancano userId e shippingAddressId -> scatta validazione Create

		mockMvc.perform(post("/api/orders/checkout")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(3)
	public void listAllOrdersTest() throws Exception {
		log.debug("listAllOrdersTest");
		MvcResult result = mockMvc.perform(get("/api/orders"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<OrdersRes> list = objectMapper.readValue(json, new TypeReference<List<OrdersRes>>() {});
		list.forEach(o -> log.debug(o.toString()));
	}

	@Test
	@Order(4)
	public void listOrdersByUserTest() throws Exception {
		log.debug("listOrdersByUserTest");
		mockMvc.perform(get("/api/orders/user/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(5)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");
		mockMvc.perform(get("/api/orders/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(6)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError");
		mockMvc.perform(get("/api/orders/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(7)
	public void getByOrderNumberTest() throws Exception {
		log.debug("getByOrderNumberTest");
		String orderNum = (createdOrderNumber != null) ? createdOrderNumber : "ORD-1";
		mockMvc.perform(get("/api/orders/number/" + orderNum))
				.andExpect(status().isOk());
	}

	@Test
	@Order(8)
	public void getByOrderNumberTestError() throws Exception {
		log.debug("getByOrderNumberTestError");
		mockMvc.perform(get("/api/orders/number/INVALID-ORDER-9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(9)
	public void updateOrderStatusTest() throws Exception {
		log.debug("updateOrderStatusTest");
		OrdersReq req = new OrdersReq();
		req.setId(1);
		req.setStatus("SHIPPED");

		mockMvc.perform(put("/api/orders/status")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk());
	}

	@Test
	@Order(10)
	public void updateOrderStatusTestError() throws Exception {
		log.debug("updateOrderStatusTestError");
		OrdersReq req = new OrdersReq();
		req.setId(9999);
		req.setStatus("SHIPPED");

		mockMvc.perform(put("/api/orders/status")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}
}