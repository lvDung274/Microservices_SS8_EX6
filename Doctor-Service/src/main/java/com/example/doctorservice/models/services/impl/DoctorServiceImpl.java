package com.example.doctorservice.models.services.impl;

import com.example.doctorservice.exceptions.HttpNotFoundException;
import com.example.doctorservice.models.entities.Doctor;
import com.example.doctorservice.models.repositories.DoctorRepository;
import com.example.doctorservice.models.services.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {
    private final DoctorRepository doctorRepository;

    @Override
    public Doctor findByDoctorId(Long doctorId) {
        return doctorRepository.findByDoctorId(doctorId)
                .orElseThrow(() -> new HttpNotFoundException("Doctor not found with id = " + doctorId));
    }
}
