package com.example.doctorservice.models.services;

import com.example.doctorservice.models.entities.Doctor;

public interface DoctorService {
    Doctor findByDoctorId(Long doctorId);
}
