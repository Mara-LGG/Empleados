package com.Empleados.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Empleados.Models.Employee;
import com.Empleados.Models.Jobs;
import com.Empleados.Services.EmployeeService;

@RestController
@RequestMapping(path="employees")
@CrossOrigin
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	
	// http://localhost:9000/employees/show
	@GetMapping(path="/show")
	public List<Employee>showEmployees(){
		return employeeService.showEmployees();
	} // mostrar

	// http://localhost:9000/employees/create
	@PostMapping("/create")
	public ResponseEntity<Employee> create(@RequestBody Employee employee) {
		Employee creado = employeeService.createEmployees(employee);
		return ResponseEntity.status(HttpStatus.CREATED).body(creado);
	}

	// http://localhost:9000/employees/by-job
	@PostMapping("/by-job")
	public ResponseEntity<List<Employee>> findByJob(@RequestBody Jobs job) {
		List<Employee> lista = employeeService.getEmployeesByJob(job);
		return ResponseEntity.ok(lista);
	}

}// class EmployeController


















