package com.odontogama.scheduling.appointment.application.usecase;

import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.domain.model.AppointmentStatus;
import com.odontogama.scheduling.appointment.domain.repository.AppointmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.jboss.logging.MDC.get;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@ExtendWith(MockitoExtension.class)
public class ListAppointmentsByDateUseCaseTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private ListAppointmentsByDateUseCase useCase;


    @Test
    void shouldReturnAppointmentsOfTheDay() {
        LocalDateTime dayStart = LocalDateTime.of(2026, 12, 18, 0, 0);
        LocalDateTime nextDayStart = LocalDateTime.of(2026, 12, 19, 0, 0);

        Appointment appointment = Appointment.reconstruct(1L, 1L, 12L,
                dayStart.plusHours(9), dayStart.plusHours(10),
                AppointmentStatus.SCHEDULED, dayStart.minusDays(1));

        when(appointmentRepository.findByPeriod(dayStart, nextDayStart))
                .thenReturn(List.of(appointment));

        List<Appointment> result = useCase.execute(LocalDate.of(2026, 12, 18));

        assertEquals(List.of(appointment), result);
    }

}
