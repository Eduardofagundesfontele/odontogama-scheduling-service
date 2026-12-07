package com.odontogama.scheduling.patient.presentation.controller;

import com.odontogama.scheduling.infrastructure.security.JwtAuthenticationFilter;
import com.odontogama.scheduling.infrastructure.security.JwtService;
import com.odontogama.scheduling.infrastructure.security.SecurityConfig;
import com.odontogama.scheduling.patient.application.usecase.RegisterPatientUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PatientController.class)
@Import({SecurityConfig.class, JwtService.class, JwtAuthenticationFilter.class})
public class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RegisterPatientUseCase registerPatientUseCase;

    @Test
    void returns401WhenNoToken() throws Exception {
        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "PROFESSIONAL")
    void returns403WhenNotAdmin() throws Exception{
        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isForbidden());

    }

}
