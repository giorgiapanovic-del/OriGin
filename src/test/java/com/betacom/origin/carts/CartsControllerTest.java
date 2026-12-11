package com.betacom.origin.carts;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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
import com.betacom.origin.DTO.output.CartsRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(roles = "ADMIN")
public class CartsControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void addItemProductTest() throws Exception {
		log.debug("addItemProductTest");
		CartItemsReq req = new CartItemsReq();
		req.setUserId(1);
		req.setProductId(1);
		req.setQuantity(2);

		mockMvc.perform(post("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated());
	}

	@Test
	@Order(2)
	public void addItemSecondProductTest() throws Exception {
		log.debug("addItemSecondProductTest");
		CartItemsReq req = new CartItemsReq();
		req.setUserId(1);
		req.setProductId(1);
		req.setQuantity(1);

		mockMvc.perform(post("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated());
	}

	@Test
	@Order(3)
	public void addItemTestError() throws Exception {
		log.debug("addItemTestError");
		CartItemsReq req = new CartItemsReq(); // Mancano userId e quantity -> scatta validazione Create

		mockMvc.perform(post("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(4)
	public void getCartByUserIdTest() throws Exception {
		log.debug("getCartByUserIdTest");
		MvcResult result = mockMvc.perform(get("/api/carts/1"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		CartsRes res = objectMapper.readValue(json, CartsRes.class);
		log.debug("Cart retrieved: {}", res);
	}

	@Test
	@Order(5)
	public void getCartByUserIdTestError() throws Exception {
		log.debug("getCartByUserIdTestError");
		mockMvc.perform(get("/api/carts/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(6)
	public void updateItemQuantityTest() throws Exception {
		log.debug("updateItemQuantityTest");
		CartItemsReq req = new CartItemsReq();
		req.setId(1);
		req.setQuantity(5);

		mockMvc.perform(put("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk());
	}

	@Test
	@Order(7)
	public void updateItemQuantityTestError() throws Exception {
		log.debug("updateItemQuantityTestError");
		CartItemsReq req = new CartItemsReq();
		req.setId(9999);
		req.setQuantity(0); // Scatta @Min(1)

		mockMvc.perform(put("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(8)
	public void removeItemTest() throws Exception {
		log.debug("removeItemTest");
		mockMvc.perform(delete("/api/carts/items/1"))
				.andExpect(status().isNoContent());
	}

	@Test
	@Order(9)
	public void removeItemTestError() throws Exception {
		log.debug("removeItemTestError");
		mockMvc.perform(delete("/api/carts/items/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(10)
	public void clearCartTest() throws Exception {
		log.debug("clearCartTest");
		mockMvc.perform(delete("/api/carts/clear/1"))
				.andExpect(status().isNoContent());
	}

	@Test
	@Order(11)
	public void clearCartTestError() throws Exception {
		log.debug("clearCartTestError");
		mockMvc.perform(delete("/api/carts/clear/9999"))
				.andExpect(status().isBadRequest());
	}
}