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
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MvcResult;

import com.betacom.origin.BaseControllerTest;
import com.betacom.origin.DTO.input.CartItemsReq;
import com.betacom.origin.DTO.output.CartsRes;
import com.betacom.origin.models.Products;
import com.betacom.origin.repositories.IProductsRepository;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(roles = "ADMIN")
public class CartsControllerTest extends BaseControllerTest {

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private IProductsRepository productsRepository;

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
	public void addItemBothIdsErrorTest() throws Exception {
		log.debug("addItemBothIdsErrorTest");
		// Copre il ramo if (hasProduct == hasCustomGin) con entrambi valorizzati
		CartItemsReq req = new CartItemsReq();
		req.setUserId(1);
		req.setProductId(1);
		req.setCustomGinId(1);
		req.setQuantity(1);

		mockMvc.perform(post("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(4)
	public void addItemNeitherIdErrorTest() throws Exception {
		log.debug("addItemNeitherIdErrorTest");
		// Copre il ramo if (hasProduct == hasCustomGin) con entrambi null
		CartItemsReq req = new CartItemsReq();
		req.setUserId(1);
		req.setQuantity(1);

		mockMvc.perform(post("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(5)
	public void addItemProductNotFoundErrorTest() throws Exception {
		log.debug("addItemProductNotFoundErrorTest");
		CartItemsReq req = new CartItemsReq();
		req.setUserId(1);
		req.setProductId(9999);
		req.setQuantity(1);

		mockMvc.perform(post("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(6)
	public void addItemInsufficientStockErrorTest() throws Exception {
		log.debug("addItemInsufficientStockErrorTest");
		// Copre il controllo stockQuantity superato
		CartItemsReq req = new CartItemsReq();
		req.setUserId(1);
		req.setProductId(1);
		req.setQuantity(99999);

		mockMvc.perform(post("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(7)
	public void addItemInactiveProductErrorTest() throws Exception {
		log.debug("addItemInactiveProductErrorTest");
		Products p = productsRepository.findById(1).orElse(null);
		if (p != null) {
			p.setIsActive(false);
			productsRepository.save(p);

			try {
				CartItemsReq req = new CartItemsReq();
				req.setUserId(1);
				req.setProductId(1);
				req.setQuantity(1);

				mockMvc.perform(post("/api/carts/items")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(req)))
						.andExpect(status().isBadRequest());
			} finally {
				// Ripristina isActive = true per non impattare i test successivi
				p.setIsActive(true);
				productsRepository.save(p);
			}
		}
	}

	@Test
	@Order(8)
	public void addItemCustomGinNotFoundErrorTest() throws Exception {
		log.debug("addItemCustomGinNotFoundErrorTest");
		CartItemsReq req = new CartItemsReq();
		req.setUserId(1);
		req.setCustomGinId(9999);
		req.setQuantity(1);

		mockMvc.perform(post("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(9)
	public void addItemTestError() throws Exception {
		log.debug("addItemTestError");
		CartItemsReq req = new CartItemsReq();

		mockMvc.perform(post("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(10)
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
	@Order(11)
	public void getCartByUserIdTestError() throws Exception {
		log.debug("getCartByUserIdTestError");
		mockMvc.perform(get("/api/carts/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(12)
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
	@Order(13)
	public void updateItemQuantityExcessiveStockErrorTest() throws Exception {
		log.debug("updateItemQuantityExcessiveStockErrorTest");
		CartItemsReq req = new CartItemsReq();
		req.setId(1);
		req.setQuantity(99999);

		mockMvc.perform(put("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(14)
	public void updateItemQuantityTestError() throws Exception {
		log.debug("updateItemQuantityTestError");
		CartItemsReq req = new CartItemsReq();
		req.setId(9999);
		req.setQuantity(0);

		mockMvc.perform(put("/api/carts/items")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(15)
	public void removeItemTest() throws Exception {
		log.debug("removeItemTest");
		mockMvc.perform(delete("/api/carts/items/1"))
				.andExpect(status().isNoContent());
	}

	@Test
	@Order(16)
	public void removeItemTestError() throws Exception {
		log.debug("removeItemTestError");
		mockMvc.perform(delete("/api/carts/items/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(17)
	public void clearCartTest() throws Exception {
		log.debug("clearCartTest");
		mockMvc.perform(delete("/api/carts/clear/1"))
				.andExpect(status().isNoContent());
	}

	@Test
	@Order(18)
	public void clearCartTestError() throws Exception {
		log.debug("clearCartTestError");
		mockMvc.perform(delete("/api/carts/clear/9999"))
				.andExpect(status().isBadRequest());
	}
}