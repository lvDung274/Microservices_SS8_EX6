package com.example.appointmentservice.models.services;

import com.example.appointmentservice.models.dto.response.InsuranceCheckResponse;
import java.util.concurrent.CompletableFuture;

public interface InsuranceService {

    CompletableFuture<InsuranceCheckResponse> checkInsurance(Long patientId);
}
