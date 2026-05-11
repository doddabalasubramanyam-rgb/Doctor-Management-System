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

import com.example.Hospital.entity.Doctor;
import com.example.Hospital.services.Doctorservice;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final Doctorservice doctorservice;
    
    @PostMapping
    public Doctor saveDoctor(@RequestBody Doctor doctor) {
        return doctorservice.saveDoctor(doctor);
    }
    
    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorservice.getAllDoctors();
    }
    
   @DeleteMapping("/{id}")
public ResponseEntity<String> deleteDoctor(@PathVariable Long id) {
    doctorservice.deleteDoctor(id);
    return ResponseEntity.ok("Doctor deleted successfully");
}
}
