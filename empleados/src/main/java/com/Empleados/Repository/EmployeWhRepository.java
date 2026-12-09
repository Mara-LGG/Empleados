package com.Empleados.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Empleados.Models.EmployeeWorkedHours;

public interface EmployeWhRepository extends JpaRepository<EmployeeWorkedHours, Integer> {

} // interface EmployeWhRepository
