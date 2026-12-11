package com.odontogama.scheduling.patient.domain.model;

import org.junit.jupiter.api.Test;
import org.springframework.security.test.context.support.WithMockUser;

import java.time.LocalDate;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PatientTest {

    @Test
    void newPatientStartsActive() {
        Patient patient = Patient.create(
                "Maria Silva",
                "12345678901",
                "61999998888",
                "maria@email.com",
                LocalDate.of(1990, 5, 10));

        assertThat(patient.isActive()).isTrue();
    }

    @Test
    void rejectsBlankName(){
        assertThatThrownBy(()-> Patient.create(
                "  ",
                "12345678901",
                "61999998888",
                "maria@email.com",
                LocalDate.of(1990, 5, 10)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsFutureBirthDate() {
        assertThatThrownBy(() -> Patient.create(
                "Maria Silva",
                "12345678901",
                "61999998888",
                "maria@email.com",
                LocalDate.now().plusDays(1)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsCpfWithoutElevenDigits(){
        assertThatThrownBy(() -> Patient.create(
                "Maria Silva",
                "123",
                "61999998888",
                "maria@email.com",
                LocalDate.of(1990, 5, 10)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void returns201WhenAdminRegistersPatient() throws Exception {

    }

}
