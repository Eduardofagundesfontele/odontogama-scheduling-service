package com.odontogama.scheduling.patient.presentation.controller;

import com.odontogama.scheduling.patient.application.usecase.RegisterPatientUseCase;
import com.odontogama.scheduling.patient.domain.Patient;
import com.odontogama.scheduling.patient.presentation.dto.request.RegisterPatientRequest;
import com.odontogama.scheduling.patient.presentation.dto.response.PatientResponse;
import com.odontogama.scheduling.patient.presentation.mapper.PatientPresentationMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientPresentationMapper mapper;
    private final RegisterPatientUseCase registerPatientUseCase;


    @PostMapping
    public ResponseEntity<PatientResponse> register(@Valid @RequestBody RegisterPatientRequest request) {
        Patient patient = registerPatientUseCase.execute(
                request.name(),
                request.cpf(),
                request.phone(),
                request.email(),
                request.birthDate());

        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(patient));
    }

}
