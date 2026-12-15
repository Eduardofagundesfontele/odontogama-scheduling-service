package com.odontogama.scheduling.patient.infrastructure.persistence.mapper;

import com.odontogama.scheduling.patient.domain.model.Patient;
import com.odontogama.scheduling.patient.infrastructure.persistence.entity.PatientEntity;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface PatientPersistenceMapper {

    PatientEntity toEntity(Patient patient);

    default Patient toDomain(PatientEntity entity) {
        if (entity == null) return null;
        return Patient.reconstruct(entity.getId(), entity.getName(), entity.getCpf(),
                entity.getPhone(), entity.getEmail(), entity.getBirthDate(),
                entity.getActive(), entity.getCreatedAt());
    }
}
