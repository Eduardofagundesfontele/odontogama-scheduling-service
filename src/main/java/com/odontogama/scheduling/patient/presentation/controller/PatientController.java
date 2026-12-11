package com.odontogama.scheduling.patient.presentation.controller;

import com.odontogama.scheduling.patient.application.usecase.FindPatientByIdUseCase;
import com.odontogama.scheduling.patient.application.usecase.ListPatientsUseCase;
import com.odontogama.scheduling.patient.application.usecase.RegisterPatientUseCase;
import com.odontogama.scheduling.patient.domain.model.Patient;
import com.odontogama.scheduling.patient.presentation.dto.request.RegisterPatientRequest;
import com.odontogama.scheduling.patient.presentation.dto.response.PatientResponse;
import com.odontogama.scheduling.patient.presentation.mapper.PatientPresentationMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientPresentationMapper mapper;
    private final RegisterPatientUseCase registerPatientUseCase;
    private final ListPatientsUseCase listPatientsUseCase;
    private final FindPatientByIdUseCase findPatientByIdUseCase;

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

    @GetMapping
    public ResponseEntity<List<PatientResponse>> list() {

        List<Patient> patients = listPatientsUseCase.execute();

        return ResponseEntity.ok(mapper.toResponseList(patients));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponse> findById(@PathVariable Long id) {

        Patient patient = findPatientByIdUseCase.execute(id);

        return ResponseEntity.ok(mapper.toResponse(patient));

    }
}
