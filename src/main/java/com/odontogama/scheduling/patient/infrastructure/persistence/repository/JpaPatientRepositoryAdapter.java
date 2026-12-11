package com.odontogama.scheduling.patient.infrastructure.persistence.repository;

import com.odontogama.scheduling.patient.domain.model.Patient;
import com.odontogama.scheduling.patient.domain.repository.PatientRepository;
import com.odontogama.scheduling.patient.infrastructure.persistence.entity.PatientEntity;
import com.odontogama.scheduling.patient.infrastructure.persistence.mapper.PatientPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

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

    @Override
    public Optional<Patient> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Patient> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }
}
