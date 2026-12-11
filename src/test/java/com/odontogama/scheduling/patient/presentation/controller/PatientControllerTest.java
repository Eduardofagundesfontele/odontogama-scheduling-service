package com.odontogama.scheduling.patient.presentation.controller;

import com.odontogama.scheduling.infrastructure.security.JwtAuthenticationFilter;
import com.odontogama.scheduling.infrastructure.security.JwtService;
import com.odontogama.scheduling.infrastructure.security.SecurityConfig;
import com.odontogama.scheduling.patient.application.usecase.FindPatientByIdUseCase;
import com.odontogama.scheduling.patient.application.usecase.ListPatientsUseCase;
import com.odontogama.scheduling.patient.application.usecase.RegisterPatientUseCase;
import com.odontogama.scheduling.patient.domain.model.Patient;
import com.odontogama.scheduling.patient.domain.exception.PatientErrorCode;
import com.odontogama.scheduling.patient.domain.exception.PatientException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.odontogama.scheduling.patient.presentation.mapper.PatientPresentationMapperImpl;

@WebMvcTest(PatientController.class)
@Import({SecurityConfig.class, JwtService.class, JwtAuthenticationFilter.class, PatientPresentationMapperImpl.class})
public class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ListPatientsUseCase listPatientsUseCase;

    @MockitoBean
    private FindPatientByIdUseCase findPatientByIdUseCase;


    private static final Patient SAVED_PATIENT = Patient.reconstruct(1L, "Maria Silva", "12345678901",
            "11999999999", "maria@email.com", LocalDate.of(1990, 5, 10), true, LocalDateTime.now());

    private static final String VALID_BODY = """
            {"name":"Maria Silva","cpf":"12345678901","phone":"11999999999",
             "email":"maria@email.com","birthDate":"1990-05-10"}
            """;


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
    void returns401WhenListingWithoutToken() throws Exception {
        mockMvc.perform(get("/patients"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "PROFESSIONAL")
    void returns403WhenProfessionalListsPatients() throws Exception {
        mockMvc.perform(get("/patients"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "PROFESSIONAL")
    void returns403WhenProfessional() throws Exception {
        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isForbidden());

    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void returns201WhenAdminRegistersPatient() throws Exception {
        //Arrange
        when(registerPatientUseCase.execute(any(), any(), any(), any(), any())).thenReturn(SAVED_PATIENT);

        //Act
        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BODY))

                //Assert
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Maria Silva"))
                .andExpect(jsonPath("$.active").value(true));
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns201WhenReceptionistRegistersPatient() throws Exception {
        //Arrange
        when(registerPatientUseCase.execute(any(), any(), any(), any(), any())).thenReturn(SAVED_PATIENT);

        //Act
        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BODY))

                //Assert
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Maria Silva"))
                .andExpect(jsonPath("$.active").value(true));
    }


    @Test
    @WithMockUser(roles = "ADMIN")
    void returns400WhenCpfIsInvalid() throws Exception {
        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Maria Silva","cpf":"123","phone":"11999999999",
                                 "email":"maria@email.com","birthDate":"1990-05-10"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.errors[0].field").value("cpf"));
        ;
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void returns409WhenCpfAlreadyExists() throws Exception {
        // Arrange
        when(registerPatientUseCase.execute(any(), any(), any(), any(), any()))
                .thenThrow(new PatientException(PatientErrorCode.CPF_ALREADY_EXISTS));

        // Act
        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BODY))


                // Assert
                .andExpect(status().isConflict());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void returns400WhenNameIsTooLong() throws Exception {
        String longName = "a".repeat(121);

        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"%s","cpf":"12345678901","phone":"11999999999",
                                 "email":"maria@email.com","birthDate":"1990-05-10"}
                                """.formatted(longName)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors[0].field").value("name"));
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns200WithPatientList() throws Exception {
        //Arrange
        when(listPatientsUseCase.execute()).thenReturn(List.of(SAVED_PATIENT));

        //Act
        mockMvc.perform(get("/patients"))

                //Assert
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Maria Silva"));
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns200WhenPatientIsFound() throws Exception {
        //Arrange
        when(findPatientByIdUseCase.execute(1L)).thenReturn(SAVED_PATIENT);

        //Act
        mockMvc.perform(get("/patients/1"))

                //Assert
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Maria Silva"));
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns404WhenPatientNotFound() throws Exception {
        // Arrange
        when(findPatientByIdUseCase.execute(99L))
            .thenThrow(new PatientException(PatientErrorCode.PATIENT_NOT_FOUND));

        // Act
        mockMvc.perform(get("/patients/99"))

                // Assert
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("PATIENT_002"));
    }

    @Test
    void returns401WhenFindingByIdWithoutToken() throws Exception {

        mockMvc.perform(get("/patients/1"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "PROFESSIONAL")
    void returns403WhenProfessionalFindsPatientById() throws Exception {

        mockMvc.perform(get("/patients/1"))
                .andExpect(status().isForbidden());
    }


}
