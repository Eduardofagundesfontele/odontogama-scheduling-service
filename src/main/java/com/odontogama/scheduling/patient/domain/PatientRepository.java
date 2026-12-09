package com.odontogama.scheduling.patient.domain;

import java.util.List;

public interface PatientRepository {

    Patient save(Patient patient);

    boolean existsByCpf(String cpf);

    List<Patient> findAll();
}
