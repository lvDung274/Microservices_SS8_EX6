package com.example.appointmentservice.clients;

import com.example.appointmentservice.models.dto.response.InsuranceCheckResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Insurance-Service", path = "api/v1/insurances")
public interface InsuranceClient {

    @GetMapping("/{patientId}/eligibility")
    InsuranceCheckResponse checkEligibility(@PathVariable Long patientId);
}
