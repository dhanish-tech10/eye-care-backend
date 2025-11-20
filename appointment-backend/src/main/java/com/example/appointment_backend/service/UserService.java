package com.example.appointment_backend.service;

import com.example.appointment_backend.model.UserAccount;
import com.example.appointment_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService{
	@Autowired
	private UserRepository userRepository;
	
	public Optional<UserAccount>findbyUsername(String username){
		return userRepository.findbyUsername(username);
	}
	
}