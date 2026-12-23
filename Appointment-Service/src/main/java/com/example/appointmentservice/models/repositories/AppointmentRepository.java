package com.example.appointmentservice.models.repositories;

import com.example.appointmentservice.models.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}
