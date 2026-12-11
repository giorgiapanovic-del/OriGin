package com.betacom.origin.botanicals;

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

import com.betacom.origin.DTO.input.BotanicalsReq;
import com.betacom.origin.DTO.output.BotanicalsRes;
import com.betacom.origin.DTO.output.ResponseRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(roles = "ADMIN")
public class BotanicalsControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void createBotanicalTest() throws Exception {
		log.debug("createBotanicalTest");
		BotanicalsReq req = new BotanicalsReq();
		req.setCategoryId(1);
		req.setName("Ginepro Toscano");
		req.setDescription("Bacche di ginepro selezionate");
		req.setAromaticNotes("Resinoso, balsamico");
		req.setExtraPrice(new BigDecimal("2.50"));
		req.setImageUrl("ginepro.jpg");
		req.setIsAvailable(true);

		MvcResult result = mockMvc.perform(post("/rest/Botanicals/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseRes res = objectMapper.readValue(json, ResponseRes.class);
		log.debug("rc create botanical: {}", res.getMsg());

		// Seconda botanica (id = 2) da eliminare nel test di delete, lasciando id = 1 nel DB
		BotanicalsReq req2 = new BotanicalsReq();
		req2.setCategoryId(1);
		req2.setName("Botanica Temporanea");
		req2.setDescription("Da eliminare");
		req2.setAromaticNotes("Speziato");
		req2.setExtraPrice(new BigDecimal("1.50"));
		req2.setImageUrl("temp.jpg");
		req2.setIsAvailable(true);

		mockMvc.perform(post("/rest/Botanicals/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req2)))
				.andExpect(status().isCreated());
	}

	@Test
	@Order(2)
	public void createBotanicalTestError() throws Exception {
		log.debug("createBotanicalTestError");
		BotanicalsReq req = new BotanicalsReq(); 

		mockMvc.perform(post("/rest/Botanicals/create")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(3)
	public void listAllBotanicalsTest() throws Exception {
		log.debug("listAllBotanicalsTest");
		MvcResult result = mockMvc.perform(get("/rest/Botanicals/list"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<BotanicalsRes> list = objectMapper.readValue(json, new TypeReference<List<BotanicalsRes>>() {});
		list.forEach(b -> log.debug(b.toString()));
	}

	@Test
	@Order(4)
	public void listAvailableBotanicalsTest() throws Exception {
		log.debug("listAvailableBotanicalsTest");
		mockMvc.perform(get("/rest/Botanicals/listAvailable"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(5)
	public void listByCategoryTest() throws Exception {
		log.debug("listByCategoryTest");
		mockMvc.perform(get("/rest/Botanicals/listByCategory/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(6)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");
		mockMvc.perform(get("/rest/Botanicals/get/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(7)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError");
		mockMvc.perform(get("/rest/Botanicals/get/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(8)
	public void updateBotanicalTest() throws Exception {
		log.debug("updateBotanicalTest");
		BotanicalsReq req = new BotanicalsReq();
		req.setId(1);
		req.setCategoryId(1);
		req.setName("Ginepro Toscano Riserva");
		req.setDescription("Bacche di ginepro affinate");
		req.setAromaticNotes("Resinoso, speziato");
		req.setExtraPrice(new BigDecimal("3.00"));
		req.setImageUrl("ginepro_riserva.jpg");
		req.setIsAvailable(true);

		MvcResult result = mockMvc.perform(patch("/rest/Botanicals/update")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		ResponseRes res = objectMapper.readValue(json, ResponseRes.class);
		log.debug("rc update botanical: {}", res.getMsg());
	}

	@Test
	@Order(9)
	public void updateBotanicalTestError() throws Exception {
		log.debug("updateBotanicalTestError");
		BotanicalsReq req = new BotanicalsReq();
		req.setId(9999);
		req.setName("Inesistente");

		mockMvc.perform(patch("/rest/Botanicals/update")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(10)
	public void deleteBotanicalTest() throws Exception {
		log.debug("deleteBotanicalTest");
		mockMvc.perform(delete("/rest/Botanicals/delete/2"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.msg").exists());
	}

	@Test
	@Order(11)
	public void deleteBotanicalTestError() throws Exception {
		log.debug("deleteBotanicalTestError");
		mockMvc.perform(delete("/rest/Botanicals/delete/9999"))
				.andExpect(status().isBadRequest());
	}
}