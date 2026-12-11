package com.odontogama.scheduling.patient.presentation.mapper;

import com.odontogama.scheduling.patient.domain.model.Patient;
import com.odontogama.scheduling.patient.presentation.dto.response.PatientResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PatientPresentationMapper {

    PatientResponse toResponse(Patient patient);

    List<PatientResponse> toResponseList(List<Patient> patients);
}
