package com.service;

import lombok.Data;

@Data
public class HighestSalary {

	private String name;
	private int total_salary;
	
	public HighestSalary(String name, int total_salary) {
		super();
		this.name = name;
		this.total_salary = total_salary;
	}
	
	
}
