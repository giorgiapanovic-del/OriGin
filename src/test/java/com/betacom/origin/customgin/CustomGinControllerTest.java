package com.betacom.origin.customgin;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.test.web.servlet.MvcResult;

import com.betacom.origin.BaseControllerTest;
import com.betacom.origin.DTO.input.BotanicalItemReq;
import com.betacom.origin.DTO.input.CustomGinReq;
import com.betacom.origin.DTO.output.CustomGinRes;
import com.betacom.origin.enums.Roles;
import com.betacom.origin.models.Botanicals;
import com.betacom.origin.models.User;
import com.betacom.origin.repositories.IBotanicalsRepository;
import com.betacom.origin.repositories.IUserRepository;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CustomGinControllerTest extends BaseControllerTest {

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private IUserRepository userRepository;

	@Autowired
	private IBotanicalsRepository botanicalsRepository;

	private String validUserId;
	private Integer validBotanicalId;
	private Integer createdGinId = 1;

	@BeforeAll
	void ensureUserAndBotanicalExist() {
		User user = userRepository.findByUserName("testuser").orElseGet(() -> {
			User u = new User();
			u.setUserName("testuser");
			u.setEmail("testuser.gin@example.com");
			u.setPassword("Password123!");
			u.setRole(Roles.USER);
			return u;
		});
		user.setIsActive(true);
		user = userRepository.save(user);
		validUserId = String.valueOf(user.getId());

		List<Botanicals> bots = botanicalsRepository.findAll();
		if (!bots.isEmpty()) {
			validBotanicalId = bots.get(0).getId();
		} else {
			Botanicals b = new Botanicals();
			b.setName("Juniper Test");
			validBotanicalId = botanicalsRepository.save(b).getId();
		}
	}

	@Test
	@Order(1)
	public void createCustomGinTest() throws Exception {
		log.debug("createCustomGinTest");
		BotanicalItemReq item = new BotanicalItemReq();
		item.setBotanicalId(validBotanicalId);
		item.setIntensity(3);

		CustomGinReq req = new CustomGinReq();
		req.setName("My Signature Gin");
		req.setBotanicals(List.of(item));

		mockMvc.perform(post("/api/custom-gins")
				.principal(() -> validUserId)
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated());
	}

	@Test
	@Order(2)
	public void createCustomGinTestError() throws Exception {
		log.debug("createCustomGinTestError");
		CustomGinReq req = new CustomGinReq();

		mockMvc.perform(post("/api/custom-gins")
				.principal(() -> validUserId)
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
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(4)
	public void listCustomGinsByUserTest() throws Exception {
		log.debug("listCustomGinsByUserTest");
		MvcResult result = mockMvc.perform(get("/api/custom-gins")
				.principal(() -> validUserId))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<CustomGinRes> list = objectMapper.readValue(json, new TypeReference<List<CustomGinRes>>() {});
		if (!list.isEmpty() && list.get(0).getId() != null) {
			createdGinId = list.get(0).getId();
		}
		list.forEach(g -> log.debug(g.toString()));
	}

	@Test
	@Order(5)
	public void listCustomGinsByUserAndStatusTest() throws Exception {
		log.debug("listCustomGinsByUserAndStatusTest");
		mockMvc.perform(get("/api/custom-gins")
				.principal(() -> validUserId)
				.param("status", "DRAFT"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(6)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");
		mockMvc.perform(get("/api/custom-gins/" + createdGinId)
				.principal(() -> validUserId))
				.andExpect(status().isOk());
	}

	@Test
	@Order(7)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError");
		mockMvc.perform(get("/api/custom-gins/9999")
				.principal(() -> validUserId))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(8)
	public void updateCustomGinTest() throws Exception {
		log.debug("updateCustomGinTest");
		BotanicalItemReq item = new BotanicalItemReq();
		item.setBotanicalId(validBotanicalId);
		item.setIntensity(5);

		CustomGinReq req = new CustomGinReq();
		req.setName("My Updated Gin");
		req.setBotanicals(List.of(item));

		mockMvc.perform(put("/api/custom-gins/" + createdGinId)
				.principal(() -> validUserId)
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk());
	}

	@Test
	@Order(9)
	public void updateCustomGinTestError() throws Exception {
		log.debug("updateCustomGinTestError");
		BotanicalItemReq item = new BotanicalItemReq();
		item.setBotanicalId(validBotanicalId);
		item.setIntensity(4);

		CustomGinReq req = new CustomGinReq();
		req.setName("Gin Inesistente");
		req.setBotanicals(List.of(item));

		mockMvc.perform(put("/api/custom-gins/9999")
				.principal(() -> validUserId)
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(10)
	public void deleteCustomGinTest() throws Exception {
		log.debug("deleteCustomGinTest");
		mockMvc.perform(delete("/api/custom-gins/" + createdGinId)
				.principal(() -> validUserId))
				.andExpect(status().isNoContent());
	}

	@Test
	@Order(11)
	public void deleteCustomGinTestError() throws Exception {
		log.debug("deleteCustomGinTestError");
		mockMvc.perform(delete("/api/custom-gins/9999")
				.principal(() -> validUserId))
				.andExpect(status().isBadRequest());
	}
}