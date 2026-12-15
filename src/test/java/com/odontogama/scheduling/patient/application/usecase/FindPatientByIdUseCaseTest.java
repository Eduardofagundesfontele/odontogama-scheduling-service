package com.odontogama.scheduling.patient.application.usecase;

import com.odontogama.scheduling.patient.domain.model.Patient;
import com.odontogama.scheduling.patient.domain.repository.PatientRepository;
import com.odontogama.scheduling.patient.domain.exception.PatientErrorCode;
import com.odontogama.scheduling.patient.domain.exception.PatientException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FindPatientByIdUseCaseTest {

    @Mock
    private PatientRepository patientRepository;


    @InjectMocks
    private FindPatientByIdUseCase useCase;


    @Test
    void shouldReturnPatientWhenFound() {
        //Arrange
        Patient maria = Patient.create("Maria Silva", "12345678901",
                "11999999999", null, LocalDate.of(1990, 5, 10));

        when(patientRepository.findById(1L)).thenReturn(Optional.of(maria));

        //Act
        Patient result = useCase.execute(1L);

        // Assert
        assertEquals("Maria Silva", result.getName());
    }

    @Test
    void shouldThrowWhenPatientNotFound() {
        //Arrange
        when(patientRepository.findById(1L)).thenReturn(Optional.empty());

        //Act
        PatientException exception = assertThrows(PatientException.class, () -> useCase.execute(1L));

        //Assert
        assertEquals(PatientErrorCode.PATIENT_NOT_FOUND, exception.getErrorCode());
    }
}
