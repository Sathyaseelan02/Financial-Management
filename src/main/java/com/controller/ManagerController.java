package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.ApiResponse;
import com.DTO.Finance;
import com.model.Manager;
import com.service.UserService;
import com.service.ValidateService;

@RestController
@RequestMapping("/manager")
@PreAuthorize("hasRole('MANAGER')")
public class ManagerController {

	@Autowired
	ValidateService service;
	
	@Autowired
	private UserService userservice;
	
	@PostMapping("/addDetails")
	public Manager addDetails(@RequestBody Manager manager) {
		return userservice.addDetails(manager);
		
	}
	
	@GetMapping("/alldata")
	public ResponseEntity<?> getAllData() {
		List<Finance> finance = userservice.getalldata();

			ApiResponse<List<Finance>> response = new ApiResponse<List<Finance>>(true, "All User Fetched Successfully",
					finance);

			return ResponseEntity.ok(response);
		}
	
}
