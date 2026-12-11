package com.odontogama.scheduling.appointment.infrastructure.persistence.repository;

import com.odontogama.scheduling.appointment.infrastructure.persistence.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentJpaRepository extends JpaRepository<AppointmentEntity, Long> {
}
