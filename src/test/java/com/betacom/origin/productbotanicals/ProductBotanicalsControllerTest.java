package com.betacom.origin.productbotanicals;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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

import com.betacom.origin.DTO.input.ProductBotanicalsReq;
import com.betacom.origin.DTO.output.ProductBotanicalsRes;
import com.betacom.origin.DTO.output.ResponseRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(roles = "ADMIN")
public class ProductBotanicalsControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void createProductBotanicalTest() throws Exception {
		log.debug("createProductBotanicalTest");
		ProductBotanicalsReq req = new ProductBotanicalsReq();
		req.setProductId(1);
		req.setBotanicalId(1);

		MvcResult result = mockMvc.perform(post("/rest/ProductBotanicals/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseRes res = objectMapper.readValue(json, ResponseRes.class);
		log.debug("rc create product-botanical: {}", res.getMsg());
	}

	@Test
	@Order(2)
	public void createProductBotanicalTestError() throws Exception {
		log.debug("createProductBotanicalTestError");
		ProductBotanicalsReq req = new ProductBotanicalsReq(); // Mancano productId e botanicalId -> scatta validazione Create

		mockMvc.perform(post("/rest/ProductBotanicals/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(3)
	public void listAllProductBotanicalsTest() throws Exception {
		log.debug("listAllProductBotanicalsTest");
		MvcResult result = mockMvc.perform(get("/rest/ProductBotanicals/list"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<ProductBotanicalsRes> list = objectMapper.readValue(json, new TypeReference<List<ProductBotanicalsRes>>() {});
		list.forEach(pb -> log.debug(pb.toString()));
	}

	@Test
	@Order(4)
	public void listByProductTest() throws Exception {
		log.debug("listByProductTest");
		mockMvc.perform(get("/rest/ProductBotanicals/listByProduct/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(5)
	public void listByBotanicalTest() throws Exception {
		log.debug("listByBotanicalTest");
		mockMvc.perform(get("/rest/ProductBotanicals/listByBotanical/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(6)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");
		mockMvc.perform(get("/rest/ProductBotanicals/get/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(7)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError");
		mockMvc.perform(get("/rest/ProductBotanicals/get/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(8)
	public void updateProductBotanicalTest() throws Exception {
		log.debug("updateProductBotanicalTest");
		ProductBotanicalsReq req = new ProductBotanicalsReq();
		req.setId(1);
		req.setProductId(1);
		req.setBotanicalId(1);

		MvcResult result = mockMvc.perform(patch("/rest/ProductBotanicals/update")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseRes res = objectMapper.readValue(json, ResponseRes.class);
		log.debug("rc update product-botanical: {}", res.getMsg());
	}

	@Test
	@Order(9)
	public void updateProductBotanicalTestError() throws Exception {
		log.debug("updateProductBotanicalTestError");
		ProductBotanicalsReq req = new ProductBotanicalsReq();
		req.setId(9999);
		req.setProductId(1);
		req.setBotanicalId(1);

		mockMvc.perform(patch("/rest/ProductBotanicals/update")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(10)
	public void deleteProductBotanicalTest() throws Exception {
		log.debug("deleteProductBotanicalTest");
		mockMvc.perform(delete("/rest/ProductBotanicals/delete/1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists());
	}

	@Test
	@Order(11)
	public void deleteProductBotanicalTestError() throws Exception {
		log.debug("deleteProductBotanicalTestError");
		mockMvc.perform(delete("/rest/ProductBotanicals/delete/9999"))
				.andExpect(status().isBadRequest());
	}
}