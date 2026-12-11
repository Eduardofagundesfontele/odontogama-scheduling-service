package appointment.domain.model;

import com.odontogama.scheduling.appointment.domain.model.Appointment;
import com.odontogama.scheduling.appointment.domain.model.AppointmentStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class AppointmentTest {

    private static final LocalDateTime START = LocalDateTime.now().plusDays(1);

    @Test
    void newAppointmentStartsScheduled(){
        Appointment appointment = Appointment.create(1L, 12L, START, START.plusMinutes(30));

        assertThat(appointment.getStatus()).isEqualTo(AppointmentStatus.SCHEDULED);
    }

    @Test
    void rejectsEndBeforeStart() {
        assertThatThrownBy(() -> Appointment.create(1L, 12L, START, START.minusMinutes(30)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
