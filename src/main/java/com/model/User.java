package com.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Financial")
@Data
@NoArgsConstructor
public class User {

	@Id
	@GeneratedValue
	private UUID id;
	private String name;
	private int total_salary;
	private int house_expenditure;
	private int food_expenditure;
	private int medical_expenditure;
	private int mobile_expenditure;
	private int travel_expenditure;
	
	private LocalDateTime create_at;
	private LocalDateTime update_at;
	
	@PrePersist
	public void create() {
		create_at = LocalDateTime.now();
	}
	
	@PreUpdate
	public void update() {
		update_at = LocalDateTime.now();
	}
}
