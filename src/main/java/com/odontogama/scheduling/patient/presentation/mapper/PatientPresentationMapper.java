package com.odontogama.scheduling.patient.presentation.mapper;

import com.odontogama.scheduling.patient.domain.Patient;
import com.odontogama.scheduling.patient.presentation.dto.response.PatientResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PatientPresentationMapper {

    PatientResponse toResponse(Patient patient);
}
