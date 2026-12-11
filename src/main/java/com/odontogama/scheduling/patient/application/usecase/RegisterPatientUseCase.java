package com.odontogama.scheduling.patient.application.usecase;

import com.odontogama.scheduling.patient.domain.model.Patient;
import com.odontogama.scheduling.patient.domain.repository.PatientRepository;
import com.odontogama.scheduling.patient.domain.exception.PatientErrorCode;
import com.odontogama.scheduling.patient.domain.exception.PatientException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class RegisterPatientUseCase {

    private final PatientRepository patientRepository;

    public Patient execute(String name, String cpf, String phone, String email, LocalDate birthDate) {
        if (patientRepository.existsByCpf(cpf)) {
            throw new PatientException(PatientErrorCode.CPF_ALREADY_EXISTS);
        }
        Patient patient = Patient.create(name, cpf, phone, email, birthDate);

        return patientRepository.save(patient);

    }
}
