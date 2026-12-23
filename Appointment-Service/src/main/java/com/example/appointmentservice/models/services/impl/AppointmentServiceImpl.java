package com.example.appointmentservice.models.services.impl;

import com.example.appointmentservice.clients.DoctorClient;
import com.example.appointmentservice.exceptions.HttpNotFoundException;
import com.example.appointmentservice.models.dto.response.AppointmentResponse;
import com.example.appointmentservice.models.dto.response.ApiResponseError;
import com.example.appointmentservice.models.dto.response.DoctorResponse;
import com.example.appointmentservice.models.entities.Appointment;
import com.example.appointmentservice.models.repositories.AppointmentRepository;
import com.example.appointmentservice.models.services.AppointmentService;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorClient doctorClient;

    @Override
    @Retry(
            name = "retryFindById",
            fallbackMethod = "retryFallback"
    )

    @CircuitBreaker(
            name =  "doctorServiceCB",
            fallbackMethod = "getDoctorFallback"
    )

    @RateLimiter(
            name = "rateLimiterFindById",
            fallbackMethod = "rateLimiterFallBack"
    )
    public Object findById(Long id) {
        //kiem tra phòng ban có tồn tại hay không
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(()-> new HttpNotFoundException("Appointment not found with id = " +id));
        //Lấy thông tin từ doctor
        DoctorResponse doctor;
        try {
            doctor = doctorClient.findByDoctorId(id);
        } catch (FeignException ex) {
            log.warn("lấy Doctor thất bại, appointment={}, status={}", id, ex.status());
            throw ex;
        }
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getName(),
                appointment.getDescription(),
                doctor.age()
        ) ;
    }

    public ApiResponseError getDoctorFallback(Long id, Exception e) {
        log.warn("Doctor lookup failed for appointment={}", id, e);
        return new ApiResponseError("Hiện tại không thể kiểm tra thông tin bác sĩ, vui lòng thử lại sau vài giây");
    }

    public AppointmentResponse retryFallback(Long id, FeignException ex) {
        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Doctor không lấy thêm đueocj nữa",
                ex
        );
    }

    public AppointmentResponse rateLimiterFallBack(Long id, RequestNotPermitted ex) {
        log.warn("Rate limiter tá»« chá»‘i request, Appointment={}",id);
        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Too many availability requests",
                ex
        );
    }



}
