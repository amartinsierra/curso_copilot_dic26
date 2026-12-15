package com.tragsa.cursocopilot.personas;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class ApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void contextLoads() {
	}

	@Test
	void rechazaUnaConsultaSinToken() throws Exception {
		mockMvc.perform(get("/personas"))
				.andExpect(status().isUnauthorized());
	}

	@Test
	void permiteLoginConCredencialesValidas() throws Exception {
		mockMvc.perform(post("/auth/login")
					.contentType(MediaType.APPLICATION_JSON)
					.content("{\"username\":\"user\",\"password\":\"user123\"}"))
				.andExpect(status().isOk());
	}

	@Test
	void usuarioNoPuedeCrearPersonas() throws Exception {
		String token = obtenerToken("user", "user123");

		mockMvc.perform(post("/personas")
					.header("Authorization", "Bearer " + token)
					.contentType(MediaType.APPLICATION_JSON)
					.content("{\"nombre\":\"Ana\",\"dni\":\"12345678A\",\"email\":\"ana@example.com\",\"edad\":30}"))
				.andExpect(status().isForbidden());
	}

	private String obtenerToken(String username, String password) throws Exception {
		String content = mockMvc.perform(post("/auth/login")
					.contentType(MediaType.APPLICATION_JSON)
					.content("{\"username\":\"" + username + "\",\"password\":\"" + password + "\"}"))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();

		JsonNode response = objectMapper.readTree(content);
		return response.get("token").asText();
	}

}
