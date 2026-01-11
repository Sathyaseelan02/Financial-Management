package com.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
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
@Table(name = "admin")
public class Admin {
	
		@Id
		@GeneratedValue
		private UUID id;

		@Column(unique = true, nullable = false)
		private String name;

		private String role = "ADMIN";
		
		private LocalDateTime sign_up;

		@PrePersist
		public void sign_up() {
			sign_up = LocalDateTime.now();
		}

	}


