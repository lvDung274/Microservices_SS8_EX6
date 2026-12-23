package com.example.appointmentservice.controllers;

import com.example.appointmentservice.models.dto.response.InsuranceCheckResponse;
import com.example.appointmentservice.models.services.InsuranceService;
import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/patients")
@RequiredArgsConstructor
public class InsuranceController {

    private final InsuranceService insuranceService;

    @GetMapping("/{patientId}/insurance")
    public CompletableFuture<ResponseEntity<InsuranceCheckResponse>> checkInsurance(
            @PathVariable Long patientId) {
        return insuranceService.checkInsurance(patientId).thenApply(ResponseEntity::ok);
    }
}
