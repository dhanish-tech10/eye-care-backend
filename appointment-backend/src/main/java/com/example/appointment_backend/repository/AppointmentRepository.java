package com.example.appointment_backend.repository;

import com.example.appointment_backend.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByStatus(Appointment.Status status);
    List<Appointment> findByDoctorAssignedAndStatus(String doctorAssigned, Appointment.Status status);
}
