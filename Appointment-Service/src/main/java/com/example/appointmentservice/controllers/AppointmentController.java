package com.example.appointmentservice.controllers;

import com.example.appointmentservice.models.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;

    @GetMapping("/{appointmentId}")
    public ResponseEntity<Object> findById(@PathVariable Long appointmentId){
        return ResponseEntity.ok(appointmentService.findById(appointmentId));

    }
}
