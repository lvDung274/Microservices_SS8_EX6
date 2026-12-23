package com.example.doctorservice.models.repositories;

import com.example.doctorservice.models.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
    Optional<Doctor> findByDoctorId(Long doctorId);
}
