package com.example.Hospital.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.Hospital.dto.AppointmentResponse;
import com.example.Hospital.entity.Appointment;
import com.example.Hospital.repository.Appointmentrepository;
import com.example.Hospital.repository.Doctorrepository;
import com.example.Hospital.repository.Patientrepository;

@Service    
public class Appointmentservice {
    private final Appointmentrepository appointmentrepository;
    private final Patientrepository patientrepository;
    private final Doctorrepository doctorrepository;

    public Appointmentservice(Appointmentrepository appointmentrepository, 
                             Patientrepository patientrepository,
                             Doctorrepository doctorrepository) {
        this.appointmentrepository = appointmentrepository;
        this.patientrepository = patientrepository;
        this.doctorrepository = doctorrepository;
    }   

    public Appointment saveAppointment(Appointment appointment) {
        if (appointment.getPatient() != null && appointment.getPatient().getId() != null) {
            appointment.setPatient(patientrepository.findById(appointment.getPatient().getId())
                .orElseThrow(() -> new RuntimeException("Patient not found")));
        }
        if (appointment.getDoctor() != null && appointment.getDoctor().getId() != null) {
            appointment.setDoctor(doctorrepository.findById(appointment.getDoctor().getId())
                .orElseThrow(() -> new RuntimeException("Doctor not found")));
        }
        return appointmentrepository.save(appointment);
    }

    public List<AppointmentResponse> getAllAppointments() {
        return appointmentrepository.findAllWithNames().stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }   

    private AppointmentResponse convertToResponse(Appointment appointment) {
        return AppointmentResponse.builder()
            .id(appointment.getId())
            .patientName(appointment.getPatient() != null ? appointment.getPatient().getName() : "Unknown")
            .doctorName(appointment.getDoctor() != null ? appointment.getDoctor().getName() : "Unknown")
            .appointmentDate(appointment.getAppointmentDate())
            .appointmentTime(appointment.getAppointmentTime())
            .build();
    }

    public void deleteAppointment(Long id) {
        appointmentrepository.deleteById(id);
    }
}
