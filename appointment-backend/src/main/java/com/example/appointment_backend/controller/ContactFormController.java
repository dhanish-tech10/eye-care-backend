package com.example.appointment_backend.controller;

import com.example.appointment_backend.model.ContactForm;
import com.example.appointment_backend.model.Location;
import com.example.appointment_backend.service.ContactFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class ContactFormController {

    @Autowired
    private ContactFormService contactFormService;

    @PostMapping("/form/{locationId}")
    public ResponseEntity<String> submitForm(@RequestBody ContactForm form,
                                             @PathVariable Integer locationId) {
        contactFormService.saveForm(form, locationId);
        return ResponseEntity.ok("Form submitted successfully!");
    }

    @GetMapping("/locations")
    public List<Location> getAllLocations() {
        return contactFormService.getAllLocations();
    }
}
