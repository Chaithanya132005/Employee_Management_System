package com.tcs.ems.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, String>{

	Optional<Employee> findByEmail(String email);
}
