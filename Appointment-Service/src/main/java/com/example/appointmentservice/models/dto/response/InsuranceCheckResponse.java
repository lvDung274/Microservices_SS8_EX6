package com.example.appointmentservice.models.dto.response;

public record InsuranceCheckResponse(
        Long patientId,
        boolean covered,
        boolean directPayment,
        String message
) {
}
