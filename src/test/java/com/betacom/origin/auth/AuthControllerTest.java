package com.betacom.origin.auth;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.betacom.origin.DTO.input.LoginReq;
import com.betacom.origin.DTO.input.RegisterReq;
import com.betacom.origin.DTO.output.AuthRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AuthControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void registerTest() throws Exception {
		log.debug("registerTest");
		RegisterReq req = new RegisterReq();
		req.setUserName("authuser");
		req.setEmail("auth.user@example.com");
		req.setFirstName("Giulia");
		req.setLastName("Neri");
		req.setBirthDate(LocalDate.of(1998, 3, 10));
		req.setPassword("Password123!");

		MvcResult result = mockMvc.perform(post("/api/auth/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		AuthRes res = objectMapper.readValue(json, AuthRes.class);
		log.debug("Registered user auth response: {}", res);
	}

	@Test
	@Order(2)
	public void registerTestValidationError() throws Exception {
		log.debug("registerTestValidationError");
		RegisterReq req = new RegisterReq(); // Campi obbligatori mancanti -> scatta @Valid

		mockMvc.perform(post("/api/auth/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(3)
	public void registerDuplicateUserTestError() throws Exception {
		log.debug("registerDuplicateUserTestError");
		RegisterReq req = new RegisterReq();
		req.setUserName("authuser"); // Username già registrato al test 1
		req.setEmail("auth.user@example.com");
		req.setFirstName("Giulia");
		req.setLastName("Neri");
		req.setBirthDate(LocalDate.of(1998, 3, 10));
		req.setPassword("Password123!");

		mockMvc.perform(post("/api/auth/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(4)
	public void loginTest() throws Exception {
		log.debug("loginTest");
		LoginReq req = new LoginReq();
		req.setUserName("authuser");
		req.setPassword("Password123!");

		MvcResult result = mockMvc.perform(post("/api/auth/login")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		AuthRes res = objectMapper.readValue(json, AuthRes.class);
		log.debug("Login auth response: {}", res);
	}

	@Test
	@Order(5)
	public void loginTestValidationError() throws Exception {
		log.debug("loginTestValidationError");
		LoginReq req = new LoginReq(); // Mancano userName e password -> scatta @Valid

		mockMvc.perform(post("/api/auth/login")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(6)
	public void loginWrongCredentialsTestError() throws Exception {
		log.debug("loginWrongCredentialsTestError");
		LoginReq req = new LoginReq();
		req.setUserName("authuser");
		req.setPassword("WrongPassword999!");

		mockMvc.perform(post("/api/auth/login")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isUnauthorized()); // Se il GlobalExceptionHandler restituisce 400 o 403, lo allineiamo appena la lanci
	}
}