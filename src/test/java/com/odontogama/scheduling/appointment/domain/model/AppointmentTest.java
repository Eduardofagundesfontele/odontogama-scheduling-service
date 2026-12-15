package com.odontogama.scheduling.appointment.domain.model;

import com.odontogama.scheduling.appointment.domain.exception.AppointmentErrorCode;
import com.odontogama.scheduling.appointment.domain.exception.AppointmentException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AppointmentTest {

    private static final LocalDateTime START = LocalDateTime.now().plusDays(1);

    @Test
    void newAppointmentStartsScheduled(){
        Appointment appointment = Appointment.create(1L, 12L, START, START.plusMinutes(30));

        assertThat(appointment.getStatus()).isEqualTo(AppointmentStatus.SCHEDULED);
    }

    @Test
    void rejectsEndBeforeStart() {
        AppointmentException exception = assertThrows(AppointmentException.class,
                () -> Appointment.create(1L, 12L, START, START.minusMinutes(30)));

        assertThat(exception.getErrorCode()).isEqualTo(AppointmentErrorCode.INVALID_PERIOD);
    }


    @Test
    void rejectsStartInThePast() {
        LocalDateTime yesterday = LocalDateTime.now().minusDays(1);

        AppointmentException exception = assertThrows(AppointmentException.class,
                () -> Appointment.create(1L, 12L, yesterday, yesterday.plusMinutes(30)));

        assertThat(exception.getErrorCode()).isEqualTo(AppointmentErrorCode.START_IN_THE_PAST);
    }
}
