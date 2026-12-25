package com.odontogama.scheduling.appointment.application.usecase;

import com.odontogama.scheduling.appointment.application.port.PatientLookupPort;
import com.odontogama.scheduling.appointment.application.port.ProfessionalLookupPort;
import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.domain.model.AppointmentStatus;
import com.odontogama.scheduling.appointment.domain.repository.AppointmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentErrorCode;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentException;

import java.time.LocalDateTime;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ScheduleAppointmentUseCaseTest {

    private static final LocalDateTime START = LocalDateTime.now().plusDays(1);

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private PatientLookupPort patientLookupPort;

    @InjectMocks
    private ScheduleAppointmentUseCase useCase;

    @Mock
    private ProfessionalLookupPort professionalLookupPort;

    @Test
    void shouldSaveNewAppointment(){
        when(patientLookupPort.existsById(1L)).thenReturn(true);
        when(professionalLookupPort.existsById(12L)).thenReturn(true);
        when(appointmentRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Appointment result = useCase.execute(1L, 12L, START, START.plusMinutes(30));

        assertThat(result.getStatus()).isEqualTo(AppointmentStatus.SCHEDULED);
        verify(appointmentRepository).save(any());
    }

    @Test
    void shouldThrowWhenPatientDoesNotExist() {
        when(patientLookupPort.existsById(999L)).thenReturn(false);

        AppointmentException exception = assertThrows(AppointmentException.class,
                () -> useCase.execute(999L, 12L, START, START.plusMinutes(30)));

        assertThat(exception.getErrorCode()).isEqualTo(AppointmentErrorCode.PATIENT_NOT_FOUND);
        verify(appointmentRepository,never()).save(any());
    }

    @Test
    void shouldThrowWhenProfessionalIsBusy() {

        LocalDateTime end = START.plusMinutes(30);

        when(patientLookupPort.existsById(1L)).thenReturn(true);
        when(appointmentRepository.existsOverlap(12L, START, end)).thenReturn(true);

        AppointmentException exception = assertThrows(AppointmentException.class,
                () -> useCase.execute(1L, 12L, START, end));

        assertThat(exception.getErrorCode()).isEqualTo(AppointmentErrorCode.TIME_SLOT_TAKEN);
        verify(appointmentRepository, never()).save(any());
    }

    @Test
    void shouldThrowWhenProfessionalDoesNotExist() {
        when(patientLookupPort.existsById(1L)).thenReturn(true);
        when(professionalLookupPort.existsById(999L)).thenReturn(false);

        AppointmentException exception = assertThrows(AppointmentException.class,
                () -> useCase.execute(1L, 999L, START, START.plusMinutes(30)));

        assertThat(exception.getErrorCode()).isEqualTo(AppointmentErrorCode.PROFESSIONAL_NOT_FOUND);
        verify(appointmentRepository, never()).save(any());
    }



}
