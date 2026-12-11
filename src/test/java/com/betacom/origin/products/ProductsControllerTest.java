package com.betacom.origin.products;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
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

import com.betacom.origin.DTO.input.ProductsReq;
import com.betacom.origin.DTO.output.ProductsRes;
import com.betacom.origin.DTO.output.ResponseRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(roles = "ADMIN")
public class ProductsControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void createProductTest() throws Exception {
		log.debug("createProductTest");
		ProductsReq req = new ProductsReq();
		req.setName("OriGin London Dry");
		req.setDescription("Classico London Dry con ginepro e agrumi");
		req.setImageUrl("london_dry.jpg");
		req.setIsActive(true);
		req.setIsFeatured(true);
		req.setPrice(new BigDecimal("34.90"));
		req.setProductType("BOTTLE");
		req.setStockQuantity(50);

		MvcResult result = mockMvc.perform(post("/rest/Products/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseRes res = objectMapper.readValue(json, ResponseRes.class);
		log.debug("rc create product 1: {}", res.getMsg());

		// Secondo prodotto (id = 2) da eliminare nel test di delete,
		// lasciando id = 1 disponibile nel DB per ProductBotanicals, Carts e Orders
		ProductsReq req2 = new ProductsReq();
		req2.setName("Prodotto Temporaneo");
		req2.setDescription("Prodotto da eliminare");
		req2.setImageUrl("temp.jpg");
		req2.setIsActive(false);
		req2.setIsFeatured(false);
		req2.setPrice(new BigDecimal("19.90"));
		req2.setProductType("ACCESSORY");
		req2.setStockQuantity(10);

		mockMvc.perform(post("/rest/Products/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req2)))
				.andExpect(status().isCreated());
	}

	@Test
	@Order(2)
	public void createProductTestError() throws Exception {
		log.debug("createProductTestError");
		ProductsReq req = new ProductsReq(); // Mancano name, price e productType -> scatta validazione Create

		mockMvc.perform(post("/rest/Products/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(3)
	public void listAllProductsTest() throws Exception {
		log.debug("listAllProductsTest");
		MvcResult result = mockMvc.perform(get("/rest/Products/list"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<ProductsRes> list = objectMapper.readValue(json, new TypeReference<List<ProductsRes>>() {});
		list.forEach(p -> log.debug(p.toString()));
	}

	@Test
	@Order(4)
	public void listActiveProductsTest() throws Exception {
		log.debug("listActiveProductsTest");
		mockMvc.perform(get("/rest/Products/listActive"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(5)
	public void listFeaturedProductsTest() throws Exception {
		log.debug("listFeaturedProductsTest");
		mockMvc.perform(get("/rest/Products/listFeatured"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(6)
	public void listByProductTypeTest() throws Exception {
		log.debug("listByProductTypeTest");
		mockMvc.perform(get("/rest/Products/listByProductType")
				.param("productType", "BOTTLE"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(7)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");
		mockMvc.perform(get("/rest/Products/get/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(8)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError");
		mockMvc.perform(get("/rest/Products/get/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(9)
	public void updateProductTest() throws Exception {
		log.debug("updateProductTest");
		ProductsReq req = new ProductsReq();
		req.setId(1);
		req.setName("OriGin London Dry Reserve");
		req.setDescription("Versione Reserve");
		req.setImageUrl("london_dry_res.jpg");
		req.setIsActive(true);
		req.setIsFeatured(true);
		req.setPrice(new BigDecimal("39.90"));
		req.setProductType("BOTTLE");
		req.setStockQuantity(45);

		MvcResult result = mockMvc.perform(patch("/rest/Products/update")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseRes res = objectMapper.readValue(json, ResponseRes.class);
		log.debug("rc update product: {}", res.getMsg());
	}

	@Test
	@Order(10)
	public void updateProductTestError() throws Exception {
		log.debug("updateProductTestError");
		ProductsReq req = new ProductsReq();
		req.setId(9999);
		req.setName("Prodotto Inesistente");

		mockMvc.perform(patch("/rest/Products/update")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(11)
	public void deleteProductTest() throws Exception {
		log.debug("deleteProductTest");
		// Eliminiamo il secondo prodotto (id = 2) così id = 1 resta nel DB
		mockMvc.perform(delete("/rest/Products/delete/2"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists());
	}

	@Test
	@Order(12)
	public void deleteProductTestError() throws Exception {
		log.debug("deleteProductTestError");
		mockMvc.perform(delete("/rest/Products/delete/9999"))
				.andExpect(status().isBadRequest());
	}
}