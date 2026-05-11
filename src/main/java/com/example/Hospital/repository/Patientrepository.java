package com.example.Hospital.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Hospital.entity.Patient;
public interface Patientrepository extends JpaRepository<Patient, Long> {
    
}
