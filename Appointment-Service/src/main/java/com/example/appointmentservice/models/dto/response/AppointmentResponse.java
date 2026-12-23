package com.example.appointmentservice.models.dto.response;

public record AppointmentResponse(
        Long id,
        String name,
        String description,
        Integer age
) {
}
