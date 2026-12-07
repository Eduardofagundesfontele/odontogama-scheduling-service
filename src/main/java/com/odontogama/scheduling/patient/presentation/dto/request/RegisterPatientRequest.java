package com.odontogama.scheduling.patient.presentation.dto.request;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record RegisterPatientRequest(
        @NotBlank  @Size(max = 120)
        String name,

        @NotBlank @Pattern(regexp = "\\d{11}")
        String cpf,

        @NotBlank @Size(max = 20)
        String phone,

        @Email  @Size(max = 120)
        String email,

        @NotNull @Past
        LocalDate birthDate) {
}
