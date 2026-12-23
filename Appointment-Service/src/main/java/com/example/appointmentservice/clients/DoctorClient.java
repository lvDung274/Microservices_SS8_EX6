package com.example.appointmentservice.clients;

import com.example.appointmentservice.models.dto.response.DoctorResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "Doctor-service",
        path = "api/v1/doctors"
)
public interface DoctorClient {

    @GetMapping("/{doctorId}")
    DoctorResponse findByDoctorId(@PathVariable Long doctorId);
}
