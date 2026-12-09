package com.Empleados.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Empleados.Models.Employee;

public interface EmployeesRepository extends JpaRepository<Employee, Integer>{
	

} // class EmployesRepository
