package com.odontogama.scheduling.patient.application.usecase;

import com.odontogama.scheduling.patient.domain.model.Patient;
import com.odontogama.scheduling.patient.domain.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListPatientsUseCaseTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private ListPatientsUseCase useCase;


    @Test
    void shouldReturnAllPatients() {
        // Arrange
        Patient maria = Patient.create("Maria Silva", "12345678901",
                "11999999999", null, LocalDate.of(1990, 5, 10));

       when(patientRepository.findAll()).thenReturn(List.of(maria));

        // Act
        List<Patient> result = useCase.execute();

        // Assert
        assertEquals(1, result.size());

    }
}
