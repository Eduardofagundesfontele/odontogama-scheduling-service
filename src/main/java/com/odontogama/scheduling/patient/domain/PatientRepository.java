package com.odontogama.scheduling.patient.domain;

public interface PatientRepository {

    Patient save(Patient patient);

    boolean existsByCpf(String cpf);
}
