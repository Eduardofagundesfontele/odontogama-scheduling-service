package com.odontogama.scheduling.patient.domain.model;

import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
public class Patient {

    private Long id;
    private String name;
    private String cpf;
    private String phone;
    private String email;
    private LocalDate birthDate;
    private boolean active;
    private LocalDateTime createdAt;

    private Patient(String name, String cpf, String phone, String email, LocalDate birthDate) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (birthDate == null || birthDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Birth date must not be in the future");
        }
        if (cpf == null || !cpf.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF must have 11 digits");
        }
        this.name = name;
        this.email = email;
        this.cpf = cpf;
        this.phone = phone;
        this.birthDate = birthDate;
        this.active = true;

    }

    public static Patient create(String name, String cpf, String phone, String email,
                                 LocalDate birthDate) {

        return new Patient(name, cpf, phone, email, birthDate);
    }

    public static Patient reconstruct(Long id, String name, String cpf, String phone, String email,
                                      LocalDate birthDate, boolean active, LocalDateTime createdAt) {

        Patient patient = new Patient(name, cpf, phone, email, birthDate);

        patient.id = id;
        patient.active = active;
        patient.createdAt = createdAt;
        return patient;
    }
}
