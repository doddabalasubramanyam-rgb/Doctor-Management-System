package com.example.Hospital.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Hospital.entity.Patient;
import com.example.Hospital.repository.Patientrepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Patientservice {
    private final Patientrepository patientrepository;
    public Patient savePatient(Patient patient) {
        return patientrepository.save(patient);}
    public List<Patient> getAllPatients() {
        return patientrepository.findAll(); 

    }
    public void deletePatient(Long id) {
        patientrepository.deleteById(id);
    }

}
