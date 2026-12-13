package com.odontogama.scheduling.appointment.infrastructure.patient;

import com.odontogama.scheduling.appointment.application.port.PatientLookupPort;
import com.odontogama.scheduling.patient.domain.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PatientLookupAdapter implements PatientLookupPort {

    private final PatientRepository patientRepository;

    @Override
    public boolean existsById(Long patientId) {
        return patientRepository.findById(patientId).isPresent();
    }
}
