package com.example.Hospital.services;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Hospital.entity.Doctor;
import com.example.Hospital.repository.Doctorrepository;
@Service    
public class Doctorservice {
    private final Doctorrepository doctorrepository;
    public Doctorservice(Doctorrepository doctorrepository) {
        this.doctorrepository = doctorrepository;
    }       
    public Doctor saveDoctor(Doctor doctor) {
        return doctorrepository.save(doctor);
    }   
    public List<Doctor> getAllDoctors() {
        return doctorrepository.findAll(); 
    }
    public void deleteDoctor(Long id) {
        doctorrepository.deleteById(id);
    }   

}
