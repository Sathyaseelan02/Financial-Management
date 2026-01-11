package com.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "manager")
public class Manager {

	@Id
	@GeneratedValue
	private UUID id;

	private String manager_name;

	private Long ph_number;
	
	private UUID user_id;
	
	private String user_name;
	
	private LocalDateTime Created_At;

	
	@PrePersist
	public void Created_At() {
		Created_At = LocalDateTime.now();
	}


}
