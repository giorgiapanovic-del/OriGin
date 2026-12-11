package com.betacom.origin.addresses;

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
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.betacom.origin.DTO.input.AddressesReq;
import com.betacom.origin.DTO.output.AddressesRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(roles = "ADMIN")
public class AddressesControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	@Order(1)
	public void createAddressTest() throws Exception {
		log.debug("createAddressTest");
		AddressesReq req = new AddressesReq();
		req.setUtente(1);
		req.setStreet("Via Roma 10");
		req.setCity("Piacenza");
		req.setPostalCode("29121");
		req.setProvince("PC");
		req.setCountry("Italia");
		req.setIsDefault(true);

		mockMvc.perform(post("/api/addresses")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated());

		// Secondo indirizzo (id = 2) da eliminare nel test di delete, lasciando id = 1 per gli ordini
		AddressesReq req2 = new AddressesReq();
		req2.setUtente(1);
		req2.setStreet("Via Temporanea 99");
		req2.setCity("Piacenza");
		req2.setPostalCode("29121");
		req2.setProvince("PC");
		req2.setCountry("Italia");
		req2.setIsDefault(false);

		mockMvc.perform(post("/api/addresses")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req2)))
				.andExpect(status().isCreated());
	}

	@Test
	@Order(2)
	public void createAddressTestError() throws Exception {
		log.debug("createAddressTestError");
		AddressesReq req = new AddressesReq(); 

		mockMvc.perform(post("/api/addresses")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(3)
	public void listAddressesTest() throws Exception {
		log.debug("listAddressesTest");
		MvcResult result = mockMvc.perform(get("/api/addresses"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<AddressesRes> list = objectMapper.readValue(json, new TypeReference<List<AddressesRes>>() {});
		list.forEach(a -> log.debug(a.toString()));
	}

	@Test
	@Order(4)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");
		mockMvc.perform(get("/api/addresses/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(5)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError");
		mockMvc.perform(get("/api/addresses/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(6)
	public void getByUserIdTest() throws Exception {
		log.debug("getByUserIdTest");
		mockMvc.perform(get("/api/addresses/user/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(7)
	public void updateAddressTest() throws Exception {
		log.debug("updateAddressTest");
		AddressesReq req = new AddressesReq();
		req.setId(1);
		req.setUtente(1);
		req.setStreet("Corso Vittorio Emanuele 25");
		req.setCity("Piacenza");
		req.setPostalCode("29121");
		req.setProvince("PC");
		req.setCountry("Italia");
		req.setIsDefault(false);

		mockMvc.perform(put("/api/addresses")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk());
	}

	@Test
	@Order(8)
	public void updateAddressTestError() throws Exception {
		log.debug("updateAddressTestError");
		AddressesReq req = new AddressesReq();
		req.setId(9999);
		req.setUtente(1);
		req.setStreet("Via Inesistente 1");
		req.setCity("Piacenza");
		req.setPostalCode("29121");
		req.setProvince("PC");
		req.setCountry("Italia");

		mockMvc.perform(put("/api/addresses")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(9)
	public void deleteAddressTest() throws Exception {
		log.debug("deleteAddressTest");
		mockMvc.perform(delete("/api/addresses/2"))
				.andExpect(status().isNoContent());
	}

	@Test
	@Order(10)
	public void deleteAddressTestError() throws Exception {
		log.debug("deleteAddressTestError");
		mockMvc.perform(delete("/api/addresses/9999"))
				.andExpect(status().isBadRequest());
	}
}