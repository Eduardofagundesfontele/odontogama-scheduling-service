package com.odontogama.scheduling.patient.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientJpaRepository extends JpaRepository<PatientEntity, Long> {

    boolean existsByCpf(String cpf);
}
