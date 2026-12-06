package com.odontogama.scheduling.patient.presentation.dto.response;

import java.time.LocalDate;

public record PatientResponse(Long id,
                              String name,
                              String cpf,
                              String phone,
                              String email,
                              LocalDate birthDate,
                              boolean active) {
}
