package com.tcs.ems.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.tcs.ems.entity.Employee;
import com.tcs.ems.repository.EmployeeRepository;

@Service
public class EmployeeService {

	private EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}
	
	public String createEmployee(Employee employee) {
		employeeRepository.save(employee);
		return "employee data inserted";
	}
	
	public Object fetchEmployeeByEmail(String email) {
		Optional<Employee> oe=employeeRepository.findByEmail(email);
		if(oe.isPresent()) {
			return oe.get();
		}
		else {
			return "employee not found";
		}
	}
	
	public List<Employee> fetchAllEmployee() {
		return employeeRepository.findAll();
	}
	
	public String deleteEmployeeByid(String email) {
		Optional<Employee> oe= employeeRepository.findByEmail(email);
		if(oe.isPresent()) {
		 employeeRepository.deleteById(email);
		 return "data deleted";
		}else {
			return "data not found";
		}
	}
	
	public String updateEmployeeById(String email,Employee employee) {
		Optional<Employee> oe=employeeRepository.findByEmail(email);
		if(oe.isPresent()) {
			Employee e=oe.get();
			e.setEmail(employee.getEmail());
			e.setName(employee.getName());
			e.setSalary(employee.getSalary());
			e.setDepartment(employee.getDepartment());
			employeeRepository.save(e);
			return "data updated";
		}else {
			return "no data found";
		}
	}
	
}
