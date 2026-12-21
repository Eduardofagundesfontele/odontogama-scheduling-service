package com.odontogama.scheduling.appointment.infrastructure.persistence.repository;

import com.odontogama.scheduling.appointment.infrastructure.persistence.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentJpaRepository extends JpaRepository<AppointmentEntity, Long> {

    @Query("""
            SELECT COUNT(a) > 0
            FROM AppointmentEntity a
            WHERE a.professionalId = :professionalId
              AND a.startAt < :endAt
              AND a.endAt > :startAt
            """)
    boolean existsOverlap(Long professionalId, LocalDateTime startAt, LocalDateTime endAt);

    @Query("""
            SELECT a
            FROM AppointmentEntity a
            WHERE a.startAt >= :start
              AND a.startAt < :end
            ORDER BY a.startAt
            """)
    List<AppointmentEntity> findByPeriod(LocalDateTime start, LocalDateTime end);

    @Query("""
                        SELECT a
                                 FROM AppointmentEntity a
                                 WHERE a.professionalId = :professionalId
                                   AND a.startAt >= :start
                                   AND a.startAt < :end
                                 ORDER BY a.startAt
            """)
    List<AppointmentEntity> findByProfessionalAndPeriod (Long professionalId , LocalDateTime start, LocalDateTime end);
}
