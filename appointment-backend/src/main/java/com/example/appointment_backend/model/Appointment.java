//Appointment.java
package com.example.appointment_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "appointment")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String date;
    private String email;
    private String phone;
    private String time;
    private String doctorAssigned;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Status status= Status.PENDING;
    public enum Status{PENDING, COMPLETED}
    
    
    // Default constructor
    public Appointment() {}

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name; // ✅ Correct assignment
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date; // ✅ Correct assignment
    }
    
    public String getEmail() {
    	return email;
    }
    
    public void setEmail(String email) {
    	this.email=email;
    }
    
    public String getPhone() {
    	return phone;
    }
    
    public void setPhone(String phone) {
    	this.phone=phone;
    }
    
    
    public String getTime() {
    	return time;
    }
    public void setTime(String time) {
    	this.time=time;
    }
    
    public Status getStatus() {
    	return status;
    }
    	
    public void setStatus(Status status) {
    	this.status=status;
    }
 
    public String getDoctorAssigned()
    {return doctorAssigned;}
    
    public void setDoctorAssigned(String doctorAssigned)
    {
    	this.doctorAssigned=doctorAssigned;
    }
}

