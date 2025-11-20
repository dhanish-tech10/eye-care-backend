package com.example.appointment_backend.service;

import com.example.appointment_backend.model.Appointment;
import com.example.appointment_backend.model.Appointment.Status;
import com.example.appointment_backend.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repository;

    // ✅ Save new appointment
    public Appointment saveAppointment(Appointment appointment) {
        return repository.save(appointment);
    }

    // ✅ Get all appointments (for Admin)
    public List<Appointment> getAllAppointments() {
        return repository.findAll();
    }

    // ✅ Get appointment by ID
    public Optional<Appointment> getAppointmentById(Long id) {
        return repository.findById(id);
    }

    // ✅ Update appointment details
    public Appointment updateAppointment(Long id, Appointment appointmentDetails) {
        return repository.findById(id).map(appointment -> {
            appointment.setName(appointmentDetails.getName());
            appointment.setDate(appointmentDetails.getDate());
            appointment.setTime(appointmentDetails.getTime());
            appointment.setEmail(appointmentDetails.getEmail());
            return repository.save(appointment);
        }).orElse(null);
    }

    // ✅ Delete appointment
    public String deleteAppointment(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Deleted Successfully";
        } else {
            return "Appointment not found";
        }
    }

    // ✅ Update status manually (used by admin if needed)
    public Appointment updateAppointmentStatus(Long id, Status status) {
        return repository.findById(id).map(appointment -> {
            appointment.setStatus(status);
            return repository.save(appointment);
        }).orElse(null);
    }

    // ✅ Get all pending appointments
    public List<Appointment> getPendingAppointments() {
        return repository.findByStatus(Appointment.Status.PENDING);
    }

    // 🆕 Mark appointment as COMPLETED and assign doctor name
    public Appointment markAsCompleted(Long id, String doctorName) {
        Appointment appointment = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id " + id));
        appointment.setStatus(Status.COMPLETED);
        appointment.setDoctorAssigned(doctorName);
        return repository.save(appointment);
    }

    // 🆕 Get pending appointments for a specific doctor
    public List<Appointment> getPendingAppointmentsForDoctor(String doctorName) {
        return repository.findByDoctorAssignedAndStatus(doctorName, Appointment.Status.PENDING);
    }
}
