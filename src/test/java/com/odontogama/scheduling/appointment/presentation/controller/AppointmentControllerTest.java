package com.odontogama.scheduling.appointment.presentation.controller;

import com.odontogama.scheduling.appointment.application.usecase.ListAppointmentsByDateUseCase;
import com.odontogama.scheduling.appointment.application.usecase.ListMyAppointmentsUseCase;
import com.odontogama.scheduling.appointment.application.usecase.ScheduleAppointmentUseCase;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentErrorCode;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentException;
import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.domain.model.AppointmentStatus;
import com.odontogama.scheduling.appointment.presentation.mapper.AppointmentPresentationMapperImpl;
import com.odontogama.scheduling.infrastructure.security.AuthenticatedUser;
import com.odontogama.scheduling.infrastructure.security.JwtAuthenticationFilter;
import com.odontogama.scheduling.infrastructure.security.JwtService;
import com.odontogama.scheduling.infrastructure.security.SecurityConfig;
import org.jboss.logging.MDC;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static com.odontogama.scheduling.appointment.domain.exception.AppointmentErrorCode.PATIENT_NOT_FOUND;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AppointmentController.class)
@Import({SecurityConfig.class, JwtService.class, JwtAuthenticationFilter.class, AppointmentPresentationMapperImpl.class})
public class AppointmentControllerTest {

    private static final LocalDateTime START = LocalDateTime.now().plusDays(1).withNano(0);
    private static final LocalDateTime END = START.plusMinutes(30);

    private static final String VALID_BODY = """
            {"patientId":1,"professionalId":12,"startAt":"%s","endAt":"%s"}
            """.formatted(START, END);

    private static final Appointment SAVED_APPOINTMENT = Appointment.reconstruct(1L, 1L, 12L, START, END, AppointmentStatus.SCHEDULED, LocalDateTime.now());

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ScheduleAppointmentUseCase scheduleAppointmentUseCase;

    @MockitoBean
    private ListAppointmentsByDateUseCase listAppointmentsByDateUseCase;

    @MockitoBean
    private ListMyAppointmentsUseCase listMyAppointmentsUseCase;

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns201WhenReceptionistSchedulesAppointment() throws Exception {
        //Arrange
        when(scheduleAppointmentUseCase.execute(any(), any(), any(), any())).thenReturn(SAVED_APPOINTMENT);

        //Act
        mockMvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BODY))

                //Assert
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("SCHEDULED"));
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns409WhenTimeSlotIsTaken() throws Exception{
        //Arrange
        when(scheduleAppointmentUseCase.execute(any(), any(), any(), any())).thenThrow(new AppointmentException(AppointmentErrorCode.TIME_SLOT_TAKEN));

        //Act
        mockMvc.perform(post("/appointments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_BODY))
                //Assert
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("APPOINTMENT_002"));
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns404WhenPatientDoesNotExist() throws Exception{
        //Arrange
        when(scheduleAppointmentUseCase.execute(any(), any(), any(), any())).thenThrow(new AppointmentException(PATIENT_NOT_FOUND));

        //Act
        mockMvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BODY))
                //Assert
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("APPOINTMENT_001"));
    }

    @Test
    @WithMockUser(roles = "PROFESSIONAL")
    void returns403WhenProfessionalSchedulesAppointment() throws Exception {

        // Act + Assert
        mockMvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BODY))

                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void returns201WhenAdminSchedulesAppointment() throws Exception {
        //Arrange
        when(scheduleAppointmentUseCase.execute(any(), any(), any(), any())).thenReturn(SAVED_APPOINTMENT);

        //Act
        mockMvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BODY))

                //Assert
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("SCHEDULED"));
    }

    @Test
    void returns401WhenNoToken() throws Exception {

        // Act + Assert
        mockMvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BODY))

                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns400WhenPeriodIsInvalid() throws Exception{
        //Arrange
        when(scheduleAppointmentUseCase.execute(any(), any(), any(), any())).thenThrow(new AppointmentException(AppointmentErrorCode.INVALID_PERIOD));

        //Act
        mockMvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BODY))
                //Assert
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("APPOINTMENT_003"));
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns400WhenPatientIdIsMissing() throws Exception {
        String bodyWithoutPatient = """
            {"professionalId":12,"startAt":"%s","endAt":"%s"}
            """.formatted(START, END);

        mockMvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(bodyWithoutPatient))

                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.errors[0].field").value("patientId"));
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns200WithAppointmentsOfTheDay() throws Exception {
        //Arrange
        when(listAppointmentsByDateUseCase.execute(any())).thenReturn(List.of(SAVED_APPOINTMENT));

        //Act
        mockMvc.perform(get("/appointments").param("date", "2026-12-20"))

                //Assert
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns400WhenDateIsMissing() throws Exception {
        //Act
        mockMvc.perform(get("/appointments"))

                //Assert
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"));
    }
    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns400WhenDateIsInvalid() throws Exception {
        //Act
        mockMvc.perform(get("/appointments").param("date", "abc"))

                //Assert
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"));
    }

    @Test
    @WithMockUser(roles = "PROFESSIONAL")
    void returns403WhenProfessionalListsAppointments() throws Exception {
        //Act
        mockMvc.perform(get("/appointments").param("date", "2026-12-20"))

                //Assert
                .andExpect(status().isForbidden());
    }

    @Test
    void returns401WhenListingWithoutToken() throws Exception {
        //Act
        mockMvc.perform(get("/appointments").param("date", "2026-12-20"))

                //Assert
                .andExpect(status().isUnauthorized());
    }

    @Test
    void returns200WithOwnAppointmentsForProfessional() throws Exception {
        //Arrange
        AuthenticatedUser dentist = new AuthenticatedUser(12L, "dentist@odontogama.com");
        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                dentist, null, List.of(new SimpleGrantedAuthority("ROLE_PROFESSIONAL")));

        when(listMyAppointmentsUseCase.execute(eq(12L), any())).thenReturn(List.of(SAVED_APPOINTMENT));

        //Act
        mockMvc.perform(get("/appointments/me")
                        .param("date", "2026-12-20")
                        .with(authentication(auth)))

                //Assert
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    @WithMockUser(roles = "RECEPTIONIST")
    void returns403WhenReceptionistListsMyAppointments() throws Exception {
        //Act
        mockMvc.perform(get("/appointments/me").param("date", "2026-12-20"))

                //Assert
                .andExpect(status().isForbidden());
    }
    @Test
    void returns401WhenListingMyAppointmentsWithoutToken() throws Exception {
        //Act
        mockMvc.perform(get("/appointments/me").param("date", "2026-12-20"))

                //Assert
                .andExpect(status().isUnauthorized());
    }
    @Test
    @WithMockUser(roles = "PROFESSIONAL")
    void returns400WhenMyAppointmentsDateIsMissing() throws Exception {
        //Act
        mockMvc.perform(get("/appointments/me"))

                //Assert
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"));
    }

}
