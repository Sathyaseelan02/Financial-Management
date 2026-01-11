package com.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.ApiResponse;
import com.DTO.Finance;
import com.model.Manager;
import com.model.User;
import com.model.Validate;
import com.service.HighestSalary;
import com.service.UserService;
import com.service.ValidateService;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

	@Autowired
	private UserService service;

	@Autowired
	ValidateService validateservice;
	
	@GetMapping("/alldata")
	public ResponseEntity<?> getAllData() {
		List<Finance> finance = service.getalldata();

			ApiResponse<List<Finance>> response = new ApiResponse<List<Finance>>(true, "All User Fetched Successfully",
					finance);

			return ResponseEntity.ok(response);
		}
	

	@DeleteMapping("/user/{id}")
	public String DeleteIdBy(@PathVariable UUID id) {
		return service.deleteById(id);
	}

	@PutMapping("/user/{id}")
	public ResponseEntity<ApiResponse<User>> updateUser(@PathVariable UUID id, @RequestBody User user) {
		user.setId(id);
		User users = service.updateuser(id, user);

			ApiResponse<User> response = new ApiResponse<User>(true, "Data Updated by Id", users);
			return ResponseEntity.ok(response);
		}
	

	@GetMapping("/user/highestsalary")
	public ResponseEntity<ApiResponse<List<HighestSalary>>> getHighestSalary() {
		List<HighestSalary> hs = service.highestsalary();

			ApiResponse<List<HighestSalary>> response = new ApiResponse<List<HighestSalary>>(true,
					"Highest Salary Data", hs);
			return ResponseEntity.ok(response);
		}
	
	@PatchMapping("/user/{id}")
	public ResponseEntity<ApiResponse<User>> udateOne(@PathVariable UUID id, @RequestBody Map<String, Object> obj) {
		User user = service.updateone(id, obj);
 
			ApiResponse<User> response = new ApiResponse<User>(true, "Data Updated Successfully", user);
			return ResponseEntity.ok(response);
		}
	
	@PostMapping("/adduser")
	public Validate signUp(@RequestBody Validate validate) {
		return validateservice.signup(validate);

	}
	
	@PostMapping("/addadmin")
	public Validate AddAdmin(@RequestBody Validate validate) {
		return validateservice.signup(validate);

	}
	
	@PostMapping("/addmanager")
	public Validate AddManager(@RequestBody Validate validate) {
		return validateservice.signup(validate);

	}
	
	@GetMapping("/showmanagers")
	public List<Manager> show_managers(Manager manager) {
		return service.show_managers(manager);
	}
}
