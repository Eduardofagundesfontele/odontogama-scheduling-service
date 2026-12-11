package com.odontogama.scheduling.patient.domain;

import java.util.List;
import java.util.Optional;

public interface PatientRepository {

    Patient save(Patient patient);

    boolean existsByCpf(String cpf);

    Optional<Patient> findById(Long id);

    List<Patient> findAll();
}
