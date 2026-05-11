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

import com.example.Hospital.dto.AppointmentResponse;
import com.example.Hospital.entity.Appointment;
import com.example.Hospital.services.Appointmentservice;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final Appointmentservice appointmentservice;
    
    @PostMapping
    public Appointment saveAppointment(@RequestBody Appointment appointment) {
        return appointmentservice.saveAppointment(appointment);
    }
    
    @GetMapping
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentservice.getAllAppointments();
    }
    
@DeleteMapping("/{id}")
public ResponseEntity<String> deleteAppointment(@PathVariable Long id) {
    appointmentservice.deleteAppointment(id);
    return ResponseEntity.ok("Appointment deleted successfully");
}
    }

