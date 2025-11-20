package com.example.appointment_backend.repository;

import com.example.appointment_backend.model.ContactForm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactFormRepository extends JpaRepository<ContactForm,Integer>{
	
}