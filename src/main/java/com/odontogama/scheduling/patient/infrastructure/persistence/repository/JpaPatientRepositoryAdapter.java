package com.odontogama.scheduling.patient.infrastructure.persistence.repository;

import com.odontogama.scheduling.patient.domain.Patient;
import com.odontogama.scheduling.patient.domain.PatientRepository;
import com.odontogama.scheduling.patient.infrastructure.persistence.entity.PatientEntity;
import com.odontogama.scheduling.patient.infrastructure.persistence.mapper.PatientPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JpaPatientRepositoryAdapter implements PatientRepository {

    private final PatientJpaRepository jpaRepository;
    private final PatientPersistenceMapper mapper;

    @Override
    public Patient save(Patient patient) {
        PatientEntity saved = jpaRepository.save(mapper.toEntity(patient));
        return mapper.toDomain(saved);
    }

    @Override
    public boolean existsByCpf(String cpf) {
        return jpaRepository.existsByCpf(cpf);
    }
}
