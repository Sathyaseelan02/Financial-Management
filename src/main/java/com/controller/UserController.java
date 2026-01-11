package com.controller;


import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.ApiResponse;
import com.model.User;
import com.service.UserService;

@RestController
@RequestMapping("/user")
@PreAuthorize("hasRole('USER')")
public class UserController {

   

	@Autowired
	private UserService service;

	
	@PostMapping("/setamount")
	public ResponseEntity<ApiResponse<User>> SetAmount(@RequestBody User user) {
		User users = service.setamount(user);

			ApiResponse<User> response = new ApiResponse<User>(true, "Data Inserted Successfully", users);
			return ResponseEntity.ok(response);
		}
	
//	@GetMapping("/user/{id}")
//	public ResponseEntity<ApiResponse<Finance>> getById(@PathVariable UUID id) {
//		Finance finance = service.getbyid(id);
//
//			ApiResponse<Finance> response = new ApiResponse<Finance>(true, " User Fetched by Id Successfully", finance);
//
//			return ResponseEntity.ok(response);
//		}
	
	@GetMapping("/users")
	public Optional<User>  getuser(@RequestHeader("Authorization") String auth) {
		String token = auth.substring(7);
		
		return service.getuser(token);
	}
	
	}

