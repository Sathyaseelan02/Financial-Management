package com.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.model.Admin;

public interface AdminRepository extends JpaRepository<Admin,UUID> {

}
