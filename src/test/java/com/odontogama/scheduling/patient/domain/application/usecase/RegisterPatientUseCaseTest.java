package com.odontogama.scheduling.patient.domain.application.usecase;

import com.odontogama.scheduling.patient.application.usecase.RegisterPatientUseCase;
import com.odontogama.scheduling.patient.domain.Patient;
import com.odontogama.scheduling.patient.domain.PatientRepository;
import com.odontogama.scheduling.patient.domain.exception.PatientException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RegisterPatientUseCaseTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private RegisterPatientUseCase useCase;

    @Test
    void shouldRejectDuplicateCpf() {
        //Arrange
        when(patientRepository.existsByCpf("12345678901")).thenReturn(true);

        //Act
        assertThrows(PatientException.class, () ->
                useCase.execute("Ana", "12345678901", "11999999999", null, LocalDate.of(1990, 1, 1)));

        //Aseert
        verify(patientRepository,never()).save(any());
    }

    @Test
    void shouldSaveNewPatient(){
        //Arrange
        when(patientRepository.existsByCpf("12345678901")).thenReturn(false);
        when(patientRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        // Act
        Patient result = useCase.execute("Ana", "12345678901", "11999999999", null, LocalDate.of(1990, 1, 1));

        //Assert
        assertNotNull(result);
        assertEquals("Ana", result.getName());
        verify(patientRepository).save(any());

    }


}
