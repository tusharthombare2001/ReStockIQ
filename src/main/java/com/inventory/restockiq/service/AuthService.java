package com.inventory.restockiq.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.restockiq.dto.LoginRequest;
import com.inventory.restockiq.dto.RegisterRequest;
import com.inventory.restockiq.entity.User;
import com.inventory.restockiq.exception.InvalidCredentialException;
import com.inventory.restockiq.exception.UserAlreadyExistException;
import com.inventory.restockiq.repository.UserRepository;

@Service
public class AuthService {
	@Autowired
	private UserRepository userRepository;

	public String register(RegisterRequest request) {
		if (userRepository.findByEmail(request.getEmail()).isPresent()) {
			throw new UserAlreadyExistException("User already exists with this email");
		}

		User user = new User();
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		user.setRole(request.getRole());

		userRepository.save(user);
		return "user Register successfully";

	}

	public String login(LoginRequest login) {

		User user = userRepository.findByEmail(login.getEmail())
				.orElseThrow(() -> new InvalidCredentialException("Invalid email"));

		if (!user.getPassword().equals(login.getPassword())) {
			throw new InvalidCredentialException("Invalid Password");
		}
		return "User Login Successfully";
	}

}
