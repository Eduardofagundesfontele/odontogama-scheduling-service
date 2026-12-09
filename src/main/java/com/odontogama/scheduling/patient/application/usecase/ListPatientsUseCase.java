package com.odontogama.scheduling.patient.application.usecase;

import com.odontogama.scheduling.patient.domain.Patient;
import com.odontogama.scheduling.patient.domain.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListPatientsUseCase {

    private final PatientRepository patientRepository;

    public List<Patient> execute() {
        return patientRepository.findAll();
    }
}