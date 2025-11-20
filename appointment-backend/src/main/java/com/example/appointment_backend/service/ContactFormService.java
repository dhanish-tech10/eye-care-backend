package com.example.appointment_backend.service;

import com.example.appointment_backend.model.Location;
import com.example.appointment_backend.model.ContactForm;
import com.example.appointment_backend.repository.ContactFormRepository;
import com.example.appointment_backend.repository.LocationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactFormService{
	@Autowired
	private ContactFormRepository contactFormRepository;
	
	@Autowired
	private LocationRepository locationRepository;
	
	public ContactForm saveForm(ContactForm form,Integer locationId) {
		Location location=locationRepository.findById(locationId)
				.orElseThrow(()->new RuntimeException("Location not found"));
		form.setLocation(location);
		return contactFormRepository.save(form);		
	}
	
	public List<Location>getAllLocations(){
		return locationRepository.findAll();
	}
}
