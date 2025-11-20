package com.example.appointment_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name="contactform")

public class ContactForm{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable=false)
	private String name;
	
	@Column(nullable=false)
	private String email;
	
	@Column (columnDefinition="TEXT",nullable=false)
	private String message;
	
	@ManyToOne
	@JoinColumn(name="location_id",nullable=false)
	
	private Location location;
	
	public Integer getId() {return id;}
	public void setId(Integer id) {this.id=id;}
	
	public String getName() {return name;}
	public void setName(String name) {this.name=name;}
	
	public String getEmail() {return email;}
	public void setEmail(String email) {this.email=email;}
	
	public String getMessage() {return message;}
	public void setMessage(String message) {this.message=message;}
	
	public Location getLocation() {return location;}
	public void setLocation(Location location) {this.location=location;}
	
	}