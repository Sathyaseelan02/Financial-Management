package com.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.model.Validate;

@Repository
public interface ValidateRepository extends JpaRepository<Validate,UUID>{

	Optional<Validate> findByName(String name);
	
}
