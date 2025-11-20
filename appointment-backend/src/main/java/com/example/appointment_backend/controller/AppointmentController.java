//AppointmentController.java 

package com.example.appointment_backend.controller;

import com.example.appointment_backend.model.Appointment;
import com.example.appointment_backend.model.Appointment.Status;
import com.example.appointment_backend.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        return service.saveAppointment(appointment);
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return service.getAllAppointments();
    }

    @GetMapping("/{id}")
    public Optional<Appointment> getAppointmentById(@PathVariable Long id) {
        return service.getAppointmentById(id);
    }

    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        return service.updateAppointment(id, appointment);
    }

    @DeleteMapping("/{id}")
    public String deleteAppointment(@PathVariable Long id) {
        return service.deleteAppointment(id);
    }
    
    @PutMapping("/{id}/status")
    public Appointment updateAppointmentStatus(
            @PathVariable Long id,
            @RequestBody Status status) {
        return service.updateAppointmentStatus(id, status);
    }

    @GetMapping("/doctor/{doctorName}/pending")
    public List<Appointment>getPendingDoctor(@PathVariable String doctorName){
    	return service.getPendingAppointmentsForDoctor(doctorName);
    }
    
    @PutMapping("/{id}/complete")
    public Appointment completeAppointment(
            @PathVariable Long id,
            @RequestParam String doctorName) {
        return service.markAsCompleted(id, doctorName);
    }
}
