package com.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.model.User;
import com.service.HighestSalary;

@Repository
public interface UserRepository extends JpaRepository<User,UUID>{

	@Query(nativeQuery = true,value = "SELECT name,total_salary FROM financial WHERE total_salary = (SELECT MAX(total_salary) FROM financial)")
	List<HighestSalary> findByHighestSalary();

	Optional<User> findByName(String name);


}
