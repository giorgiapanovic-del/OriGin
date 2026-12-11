package com.betacom.origin.payments;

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

import com.betacom.origin.DTO.input.PaymentsReq;
import com.betacom.origin.DTO.output.PaymentsRes;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@WithMockUser(roles = "ADMIN")
public class PaymentsControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	private static String createdTransactionId;

	@Test
	@Order(1)
	public void createPaymentTest() throws Exception {
		log.debug("createPaymentTest");
		PaymentsReq req = new PaymentsReq();
		req.setOrderId(1);
		req.setProvider("STRIPE");
		req.setStatus("PENDING");
		req.setTransactionId("TXN-TEST-12345");

		MvcResult result = mockMvc.perform(post("/api/payments")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isCreated())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		PaymentsRes res = objectMapper.readValue(json, PaymentsRes.class);
		createdTransactionId = (res.getTransactionId() != null) ? res.getTransactionId() : "TXN-TEST-12345";
		log.debug("Payment created: {}", res);
	}

	@Test
	@Order(2)
	public void createPaymentTestError() throws Exception {
		log.debug("createPaymentTestError");
		PaymentsReq req = new PaymentsReq(); // Mancano provider e orderId -> scatta validazione Create

		mockMvc.perform(post("/api/payments")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(3)
	public void listAllPaymentsTest() throws Exception {
		log.debug("listAllPaymentsTest");
		MvcResult result = mockMvc.perform(get("/api/payments"))
				.andExpect(status().isOk())
				.andReturn();

		String json = result.getResponse().getContentAsString();
		List<PaymentsRes> list = objectMapper.readValue(json, new TypeReference<List<PaymentsRes>>() {});
		list.forEach(p -> log.debug(p.toString()));
	}

	@Test
	@Order(4)
	public void getByIdTest() throws Exception {
		log.debug("getByIdTest");
		mockMvc.perform(get("/api/payments/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(5)
	public void getByIdTestError() throws Exception {
		log.debug("getByIdTestError");
		mockMvc.perform(get("/api/payments/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(6)
	public void getByOrderIdTest() throws Exception {
		log.debug("getByOrderIdTest");
		mockMvc.perform(get("/api/payments/order/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(7)
	public void getByOrderIdTestError() throws Exception {
		log.debug("getByOrderIdTestError");
		mockMvc.perform(get("/api/payments/order/9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(8)
	public void getByTransactionIdTest() throws Exception {
		log.debug("getByTransactionIdTest");
		String txnId = (createdTransactionId != null) ? createdTransactionId : "TXN-TEST-12345";
		mockMvc.perform(get("/api/payments/transaction/" + txnId))
				.andExpect(status().isOk());
	}

	@Test
	@Order(9)
	public void getByTransactionIdTestError() throws Exception {
		log.debug("getByTransactionIdTestError");
		mockMvc.perform(get("/api/payments/transaction/INVALID-TXN-9999"))
				.andExpect(status().isBadRequest());
	}

	@Test
	@Order(10)
	public void updatePaymentStatusTest() throws Exception {
		log.debug("updatePaymentStatusTest");
		PaymentsReq req = new PaymentsReq();
		req.setId(1);
		req.setStatus("COMPLETED");
		req.setTransactionId("TXN-TEST-12345-CONFIRMED");

		mockMvc.perform(put("/api/payments/status")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isOk());
	}

	@Test
	@Order(11)
	public void updatePaymentStatusTestError() throws Exception {
		log.debug("updatePaymentStatusTestError");
		PaymentsReq req = new PaymentsReq();
		req.setId(9999);
		req.setStatus("COMPLETED");

		mockMvc.perform(put("/api/payments/status")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(req)))
				.andExpect(status().isBadRequest());
	}
}