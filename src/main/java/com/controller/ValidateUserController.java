package com.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.model.Validate;
import com.security.JwtUtils;
import com.service.ValidateService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/auth")
public class ValidateUserController {

	@Autowired
	ValidateService service;
	
	@Autowired
	JwtUtils jwtutils;
	

	@PostMapping("/signin")
	public ResponseEntity<Map<String,Object>> signIn(@RequestBody Validate validate, HttpServletResponse response) {
	
	if(!service.signin(validate.getName(),validate.getPassword())) {
            throw new RuntimeException("User Credentials Invalid");
	}
	else {
	
		String token = service.Accesstoken(validate.getName());
		String refreshToken = service.SaveRefreshtoken(validate.getName());
		
		// call cookie method
		service.addcookies(refreshToken, response);
		
		Map<String,Object> map = new HashMap<>();
		map.put("Message : ", "Login Successfully");
		map.put("AccessToken : ", token);
		map.put("RefreshToken : ", refreshToken);
		
		return ResponseEntity.ok(map);
	}
	}
	
	@PostMapping("/refresh")
	public ResponseEntity<Map<String,String>> TokenRotation( HttpServletRequest request, HttpServletResponse response) {
		
		return service.RefreshTokenRotation(request, response);

	}
	
	
}
