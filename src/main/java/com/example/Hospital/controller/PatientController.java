package com.example.Hospital.controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Hospital.entity.Patient;
import com.example.Hospital.services.Patientservice;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {
    private final Patientservice patientservice;
    @PostMapping
    public Patient savePatient(@RequestBody Patient patient) {
        return patientservice.savePatient(patient);
    }
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientservice.getAllPatients();
    }
@DeleteMapping("/{id}")
public ResponseEntity<String> deletePatient(@PathVariable Long id) {
    patientservice.deletePatient(id);
    return ResponseEntity.ok("Patient deleted successfully");
}
}