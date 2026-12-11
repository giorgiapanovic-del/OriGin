package com.betacom.origin.categories;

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

import com.betacom.origin.DTO.input.CategoriesReq;
import com.betacom.origin.DTO.output.ResponseRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(roles = "ADMIN")
public class CategoriesControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void createCategoryTest() throws Exception {
		log.debug("createCategoryTest");
		CategoriesReq req = new CategoriesReq();
		req.setName("Gin Artigianali");
		req.setDescription("Selezione di gin distillati artigianalmente");
		req.setDisplayOrder(1);
		req.setIsActive(true);

		MvcResult result = mockMvc.perform(post("/rest/Categories/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseRes res = objectMapper.readValue(json, ResponseRes.class);
		log.debug("rc create category 1: {}", res.getMsg());

		// Creiamo una seconda categoria (id = 2) da eliminare nel test di delete,
		// lasciando id = 1 disponibile nel DB per Botanicals e Products
		CategoriesReq req2 = new CategoriesReq();
		req2.setName("Categoria Temporanea");
		req2.setDescription("Categoria da eliminare");
		req2.setDisplayOrder(2);
		req2.setIsActive(false);

		mockMvc.perform(post("/rest/Categories/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req2)))
				.andExpect(status().isCreated());
	}

	@Test
	@Order(2)
	public void createCategoryTestError() throws Exception {
		log.debug("createCategoryTestError");
		CategoriesReq req = new CategoriesReq(); // Mancano name e displayOrder -> scatta validazione Create

		mockMvc.perform(post("/rest/Categories/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(3)
	public void listAllCategoriesTest() throws Exception {
		log.debug("listAllCategoriesTest");
		MvcResult result = mockMvc.perform(get("/rest/Categories/list"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<CategoriesReq> list = objectMapper.readValue(json, new TypeReference<List<CategoriesReq>>() {});
		list.forEach(c -> log.debug("Category: {} - {}", c.getId(), c.getName()));
	}

	@Test
	@Order(4)
	public void listActiveCategoriesTest() throws Exception {
		log.debug("listActiveCategoriesTest");
		mockMvc.perform(get("/rest/Categories/listActive"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(5)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");
		mockMvc.perform(get("/rest/Categories/get/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(6)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError");
		mockMvc.perform(get("/rest/Categories/get/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(7)
	public void updateCategoryTest() throws Exception {
		log.debug("updateCategoryTest");
		CategoriesReq req = new CategoriesReq();
		req.setId(1);
		req.setName("Gin Artigianali Premium");
		req.setDescription("Selezione premium di gin distillati");
		req.setDisplayOrder(1);
		req.setIsActive(true);

		MvcResult result = mockMvc.perform(patch("/rest/Categories/update")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseRes res = objectMapper.readValue(json, ResponseRes.class);
		log.debug("rc update category: {}", res.getMsg());
	}

	@Test
	@Order(8)
	public void updateCategoryTestError() throws Exception {
		log.debug("updateCategoryTestError");
		CategoriesReq req = new CategoriesReq();
		req.setId(9999);
		req.setName("Categoria Inesistente");

		mockMvc.perform(patch("/rest/Categories/update")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(9)
	public void deleteCategoryTest() throws Exception {
		log.debug("deleteCategoryTest");
		// Eliminiamo la seconda categoria (id = 2) così id = 1 resta nel DB
		mockMvc.perform(delete("/rest/Categories/delete/2"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists());
	}

	@Test
	@Order(10)
	public void deleteCategoryTestError() throws Exception {
		log.debug("deleteCategoryTestError");
		mockMvc.perform(delete("/rest/Categories/delete/9999"))
				.andExpect(status().isBadRequest());
	}
}