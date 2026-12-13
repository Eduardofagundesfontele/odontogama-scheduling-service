package com.odontogama.scheduling.appointment.presentation.controller;

import com.odontogama.scheduling.appointment.application.usecase.ScheduleAppointmentUseCase;
import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.domain.model.AppointmentStatus;
import com.odontogama.scheduling.appointment.presentation.mapper.AppointmentPresentationMapperImpl;
import com.odontogama.scheduling.infrastructure.security.JwtAuthenticationFilter;
import com.odontogama.scheduling.infrastructure.security.JwtService;
import com.odontogama.scheduling.infrastructure.security.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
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

}
