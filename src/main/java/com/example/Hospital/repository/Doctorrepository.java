
package com.example.Hospital.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Hospital.entity.Doctor;
public interface Doctorrepository extends JpaRepository<Doctor, Long> {
    
}