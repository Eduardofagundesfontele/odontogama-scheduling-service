package com.odontogama.scheduling.appointment.application.port;

public interface PatientLookupPort {

    boolean existsById(Long patientId);

}
