package com.example.Hospital.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.Hospital.entity.Appointment;

public interface Appointmentrepository extends JpaRepository<Appointment, Long> {
    
    // Using JPQL JOIN FETCH to retrieve doctor and patient names in a single query
    @Query("SELECT a FROM Appointment a JOIN FETCH a.doctor JOIN FETCH a.patient")
    List<Appointment> findAllWithNames();
}
