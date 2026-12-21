package com.odontogama.scheduling.appointment.infrastructure.persistence.repository;

import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.domain.repository.AppointmentRepository;
import com.odontogama.scheduling.appointment.infrastructure.persistence.entity.AppointmentEntity;
import com.odontogama.scheduling.appointment.infrastructure.persistence.mapper.AppointmentPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JpaAppointmentRepositoryAdapter implements AppointmentRepository {

    private final AppointmentJpaRepository jpaRepository;
    private final AppointmentPersistenceMapper mapper;

    @Override
    public Appointment save(Appointment appointment) {
        AppointmentEntity saved = jpaRepository.save(mapper.toEntity(appointment));
        return mapper.toDomain(saved);
    }

    @Override
    public boolean existsOverlap(Long professionalId, LocalDateTime startAt, LocalDateTime endAt) {
        return jpaRepository.existsOverlap(professionalId, startAt, endAt);
    }

    @Override
    public List<Appointment> findByPeriod(LocalDateTime start, LocalDateTime end) {
        return jpaRepository.findByPeriod(start, end).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Appointment> findByProfessionalAndPeriod(Long professionalId, LocalDateTime start, LocalDateTime end) {
        return jpaRepository.findByProfessionalAndPeriod(professionalId, start, end).stream()
                .map(mapper::toDomain)
                .toList();
    }
}
