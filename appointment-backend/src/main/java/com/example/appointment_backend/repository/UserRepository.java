package com.example.appointment_backend.repository;

import com.example.appointment_backend.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserAccount,Long>{
	Optional<UserAccount>findbyUsername(String username);
}
