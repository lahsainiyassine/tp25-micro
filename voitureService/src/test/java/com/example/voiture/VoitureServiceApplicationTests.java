package com.example.voiture;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class VoitureServiceApplicationTests {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreateVoiture() throws Exception {
        mockMvc.perform(post("/api/voiture")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"brand\":\"Dacia\",\"model\":\"Logan\",\"matricule\":\"111-A-1\",\"clientId\":1}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.brand").value("Dacia"));
    }
}
