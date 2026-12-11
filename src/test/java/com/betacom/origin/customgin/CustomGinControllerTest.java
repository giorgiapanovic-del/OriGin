package com.betacom.origin.customgin;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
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
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.betacom.origin.DTO.input.BotanicalItemReq;
import com.betacom.origin.DTO.input.CustomGinReq;
import com.betacom.origin.DTO.output.CustomGinRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(username = "testuser", roles = "USER")
public class CustomGinControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void createCustomGinTest() throws Exception {
		log.debug("createCustomGinTest");
		BotanicalItemReq item = new BotanicalItemReq();
		item.setBotanicalId(1);
		item.setIntensity(3);

		CustomGinReq req = new CustomGinReq();
		req.setName("My Signature Gin");
		req.setBotanicals(List.of(item));

		mockMvc.perform(post("/api/custom-gins")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated());
	}

	@Test
	@Order(2)
	public void createCustomGinTestError() throws Exception {
		log.debug("createCustomGinTestError");
		CustomGinReq req = new CustomGinReq(); // Mancano name e botanicals -> scatta validazione Create

		mockMvc.perform(post("/api/custom-gins")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(3)
	@WithAnonymousUser
	public void createCustomGinUnauthorizedTest() throws Exception {
		log.debug("createCustomGinUnauthorizedTest");
		CustomGinReq req = new CustomGinReq();
		req.setName("Unauthorized Gin");

		mockMvc.perform(post("/api/custom-gins")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isUnauthorized());
	}

	@Test
	@Order(4)
	public void listCustomGinsByUserTest() throws Exception {
		log.debug("listCustomGinsByUserTest");
		MvcResult result = mockMvc.perform(get("/api/custom-gins"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<CustomGinRes> list = objectMapper.readValue(json, new TypeReference<List<CustomGinRes>>() {});
		list.forEach(g -> log.debug(g.toString()));
	}

	@Test
	@Order(5)
	public void listCustomGinsByUserAndStatusTest() throws Exception {
		log.debug("listCustomGinsByUserAndStatusTest");
		// Copre il ramo if (status != null && !status.isBlank()) del Controller
		mockMvc.perform(get("/api/custom-gins").param("status", "DRAFT"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(6)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");
		mockMvc.perform(get("/api/custom-gins/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(7)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError");
		mockMvc.perform(get("/api/custom-gins/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(8)
	public void updateCustomGinTest() throws Exception {
		log.debug("updateCustomGinTest");
		BotanicalItemReq item = new BotanicalItemReq();
		item.setBotanicalId(1);
		item.setIntensity(5);

		CustomGinReq req = new CustomGinReq();
		req.setName("My Updated Gin");
		req.setBotanicals(List.of(item));

		mockMvc.perform(put("/api/custom-gins/1")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk());
	}

	@Test
	@Order(9)
	public void updateCustomGinTestError() throws Exception {
		log.debug("updateCustomGinTestError");
		BotanicalItemReq item = new BotanicalItemReq();
		item.setBotanicalId(1);
		item.setIntensity(4);

		CustomGinReq req = new CustomGinReq();
		req.setName("Gin Inesistente");
		req.setBotanicals(List.of(item));

		mockMvc.perform(put("/api/custom-gins/9999")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(10)
	public void deleteCustomGinTest() throws Exception {
		log.debug("deleteCustomGinTest");
		mockMvc.perform(delete("/api/custom-gins/1"))
				.andExpect(status().isNoContent());
	}

	@Test
	@Order(11)
	public void deleteCustomGinTestError() throws Exception {
		log.debug("deleteCustomGinTestError");
		mockMvc.perform(delete("/api/custom-gins/9999"))
				.andExpect(status().isBadRequest());
	}
}