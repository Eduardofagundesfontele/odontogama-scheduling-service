package com.odontogama.scheduling.patient.application.usecase;

import com.odontogama.scheduling.patient.domain.Patient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListPatientsUseCase {


    public List<Patient> execute(){ return List.of();}


}
