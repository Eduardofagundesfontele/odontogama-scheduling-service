package com.odontogama.scheduling.appointment.infrastructure.persistence.mapper;

import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.infrastructure.persistence.entity.AppointmentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface AppointmentPersistenceMapper {

    AppointmentEntity toEntity(Appointment appointment);

    default Appointment toDomain(AppointmentEntity entity) {
        if (entity == null) return null;
        return Appointment.reconstruct(entity.getId(), entity.getPatientId(),
                entity.getProfessionalId(), entity.getStartAt(), entity.getEndAt(),
                entity.getStatus(), entity.getCreatedAt());
    }

}
