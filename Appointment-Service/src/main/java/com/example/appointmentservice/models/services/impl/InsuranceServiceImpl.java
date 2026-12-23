package com.example.appointmentservice.models.services.impl;

import com.example.appointmentservice.clients.InsuranceClient;
import com.example.appointmentservice.models.dto.response.InsuranceCheckResponse;
import com.example.appointmentservice.models.services.InsuranceService;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeoutException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class InsuranceServiceImpl implements InsuranceService {

    private final InsuranceClient insuranceClient;

    @Override
    @TimeLimiter(name = "insuranceTimeout", fallbackMethod = "insuranceTimeoutFallback")
    public CompletableFuture<InsuranceCheckResponse> checkInsurance(Long patientId) {
        return CompletableFuture.supplyAsync(() -> insuranceClient.checkEligibility(patientId));
    }

    public CompletableFuture<InsuranceCheckResponse> insuranceTimeoutFallback(
            Long patientId, TimeoutException exception) {
        log.warn("Insurance check timed out for patient={}; continuing with direct payment", patientId);
        return CompletableFuture.completedFuture(new InsuranceCheckResponse(
                patientId,
                false,
                true,
                "Insurance check timed out; patient can pay directly"
        ));
    }
}
