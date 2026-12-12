package com.odontogama.scheduling.appointment.application.usecase;

import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.domain.model.AppointmentStatus;
import com.odontogama.scheduling.appointment.domain.repository.AppointmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ScheduleAppointmentUseCaseTest {

    private static final LocalDateTime START = LocalDateTime.now().plusDays(1);

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private ScheduleAppointmentUseCase useCase;

    @Test
    void shouldSaveNewAppointment(){

        when(appointmentRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Appointment result = useCase.execute(1L, 12L, START, START.plusMinutes(30));

        assertThat(result.getStatus()).isEqualTo(AppointmentStatus.SCHEDULED);
        verify(appointmentRepository).save(any());


    }




}
