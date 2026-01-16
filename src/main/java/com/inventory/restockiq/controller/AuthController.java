package com.inventory.restockiq.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.restockiq.dto.LoginRequest;
import com.inventory.restockiq.dto.RegisterRequest;
import com.inventory.restockiq.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public ResponseEntity<String>registerUser(@RequestBody RegisterRequest request){
		return ResponseEntity.ok(authService.register(request));
		
	}
	@PostMapping("/login")
	public ResponseEntity<String>loginUser(@RequestBody LoginRequest loginok){
		return ResponseEntity.ok(authService.login(loginok));
	}

}
