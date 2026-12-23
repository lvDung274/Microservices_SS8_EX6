package com.example.appointmentservice.models.dto.response;

public record DoctorResponse(
        Long id,
        Long doctorId,
        Integer age
) {
}
