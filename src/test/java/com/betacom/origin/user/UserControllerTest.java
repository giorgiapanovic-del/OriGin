package com.betacom.origin.user;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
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

import com.betacom.origin.DTO.input.UserReq;
import com.betacom.origin.DTO.output.UserRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(roles = "ADMIN")
public class UserControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void createUserTest() throws Exception {
		log.debug("createUserTest");
		// Primo utente (id = 1, userName = "testuser") che resterà nel DB per tutti gli altri test
		UserReq req = new UserReq();
		req.setUserName("testuser");
		req.setFirstName("Mario");
		req.setLastName("Rossi");
		req.setEmail("mario.rossi@example.com");
		req.setBirthDate(LocalDate.of(1995, 5, 15));
		req.setPassword("Password123!");

		mockMvc.perform(post("/api/user")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated());

		// Secondo utente (id = 2) da eliminare nel test di delete
		UserReq req2 = new UserReq();
		req2.setUserName("tempuser");
		req2.setFirstName("Luigi");
		req2.setLastName("Verdi");
		req2.setEmail("luigi.verdi@example.com");
		req2.setBirthDate(LocalDate.of(1992, 8, 20));
		req2.setPassword("Password123!");

		mockMvc.perform(post("/api/user")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req2)))
				.andExpect(status().isCreated());
	}

	@Test
	@Order(2)
	public void createUserTestError() throws Exception {
		log.debug("createUserTestError");
		UserReq req = new UserReq(); // Campi obbligatori mancanti -> scatta validazione Create

		mockMvc.perform(post("/api/user")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(3)
	public void listAllUsersTest() throws Exception {
		log.debug("listAllUsersTest");
		MvcResult result = mockMvc.perform(get("/api/user"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<UserRes> list = objectMapper.readValue(json, new TypeReference<List<UserRes>>() {});
		list.forEach(u -> log.debug(u.toString()));
	}

	@Test
	@Order(4)
	public void listActiveUsersTest() throws Exception {
		log.debug("listActiveUsersTest");
		mockMvc.perform(get("/api/user/listActive"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(5)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");
		mockMvc.perform(get("/api/user/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(6)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError");
		mockMvc.perform(get("/api/user/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(7)
	public void getByUserNameTest() throws Exception {
		log.debug("getByUserNameTest");
		mockMvc.perform(get("/api/user/username/testuser"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(8)
	public void getByUserNameTestError() throws Exception {
		log.debug("getByUserNameTestError");
		mockMvc.perform(get("/api/user/username/utente_inesistente_999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(9)
	public void updateUserTest() throws Exception {
		log.debug("updateUserTest");
		UserReq req = new UserReq();
		req.setId(1);
		req.setUserName("testuser");
		req.setFirstName("Mario");
		req.setLastName("Bianchi");
		req.setEmail("mario.bianchi@example.com");
		req.setBirthDate(LocalDate.of(1995, 5, 15));
		req.setPassword("NewPassword123!");

		mockMvc.perform(put("/api/user")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk());
	}

	@Test
	@Order(10)
	public void updateUserTestError() throws Exception {
		log.debug("updateUserTestError");
		UserReq req = new UserReq();
		req.setId(9999);
		req.setUserName("inesistente");

		mockMvc.perform(put("/api/user")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(11)
	public void deleteUserTest() throws Exception {
		log.debug("deleteUserTest");
		// Eliminiamo il secondo utente (id = 2) così id = 1 ("testuser") resta nel DB
		mockMvc.perform(delete("/api/user/2"))
				.andExpect(status().isNoContent());
	}

	@Test
	@Order(12)
	public void deleteUserTestError() throws Exception {
		log.debug("deleteUserTestError");
		mockMvc.perform(delete("/api/user/9999"))
				.andExpect(status().isBadRequest());
	}
}