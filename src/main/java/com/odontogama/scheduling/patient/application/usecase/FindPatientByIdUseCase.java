package com.odontogama.scheduling.patient.application.usecase;

import com.odontogama.scheduling.patient.domain.model.Patient;
import com.odontogama.scheduling.patient.domain.repository.PatientRepository;
import com.odontogama.scheduling.patient.domain.exception.PatientErrorCode;
import com.odontogama.scheduling.patient.domain.exception.PatientException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindPatientByIdUseCase {

    private final PatientRepository patientRepository;

    public Patient execute(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new PatientException(PatientErrorCode.PATIENT_NOT_FOUND));
    }
}
