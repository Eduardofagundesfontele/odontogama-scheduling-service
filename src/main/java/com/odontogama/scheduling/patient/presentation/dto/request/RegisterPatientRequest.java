package com.odontogama.scheduling.patient.presentation.dto.request;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record RegisterPatientRequest(
        @NotBlank
        String name,

        @NotBlank @Pattern(regexp = "\\d{11}")
        String cpf,

        @NotBlank
        String phone,

        @Email
        String email,

        @NotNull @Past
        LocalDate birthDate) {
}
