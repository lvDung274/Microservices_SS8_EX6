package com.example.doctorservice.controllers;

import com.example.doctorservice.models.entities.Doctor;
import com.example.doctorservice.models.services.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;

    @GetMapping("/{doctorId}")
    public ResponseEntity<Doctor> getInventoryByProductId(@PathVariable Long doctorId) {
        return ResponseEntity.ok(doctorService.findByDoctorId(doctorId));
    }
}
