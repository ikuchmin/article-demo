package com.example.demostart2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.assertj.core.api.Assertions.assertThat;


/**
 * Test class for the {@link VetRestController}
 */
@AutoConfigureMockMvc
@SpringBootTest
public class VetRestControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private VetRepository vetRepository;

    @Test
    public void create() throws Exception {
        String vetCreateDto = """
                {
                    "lastName": "Petrov"
                }""";

        MvcResult response = mockMvc.perform(post("/rest/vets")
                        .with(SecurityMockMvcRequestPostProcessors.csrf())
                        .with(SecurityMockMvcRequestPostProcessors.user("user"))
                        .content(vetCreateDto)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        String responseContent = response.getResponse().getContentAsString();

        // Parse JSON to extract ID using ObjectMapper
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(responseContent);
        Long createdVetId = jsonNode.get("id").asLong();

        Vet vet = vetRepository.findById(createdVetId).orElseThrow();

        assertThat(vet.getLastName()).isEqualTo("Petrov");
    }

    @BeforeEach
    public void setup() {

    }
}
