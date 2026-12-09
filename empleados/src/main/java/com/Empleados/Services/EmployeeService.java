package com.Empleados.Services;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.Empleados.Models.Employee;
import com.Empleados.Models.Genders;
import com.Empleados.Models.Jobs;
import com.Empleados.Repository.EmployeesRepository;
import com.Empleados.Repository.GendersRepository;
import com.Empleados.Repository.JobsRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeesRepository employeeRepository;

	@Autowired
	private JobsRepository jobsRepository;

	@Autowired
	private GendersRepository gendersRepository;

	@Transactional(readOnly = true)
	public List<Employee> showEmployees() {
		return employeeRepository.findAll();
	}

	@Transactional
	public Employee createEmployees(Employee employee) {
		List<Employee> todosLosEmpleados = employeeRepository.findAll();

		String nuevoNombre = employee.getNameEmploye() != null ? employee.getNameEmploye().trim() : "";
		String nuevoApellido = employee.getLastName() != null ? employee.getLastName().trim() : "";

		int maxId = 0;
		for (Employee existente : todosLosEmpleados) {
			if (existente.getIdEmploye() != null && existente.getIdEmploye() > maxId) {
				maxId = existente.getIdEmploye();
			} // if id

			boolean mismoNombre = existente.getNameEmploye() != null &&
					existente.getNameEmploye().trim().equalsIgnoreCase(nuevoNombre);
			boolean mismoApellido = existente.getLastName() != null &&
					existente.getLastName().trim().equalsIgnoreCase(nuevoApellido);

			if (!nuevoNombre.isEmpty() && !nuevoApellido.isEmpty() && mismoNombre && mismoApellido) {
				throw new ResponseStatusException(
						HttpStatus.CONFLICT, "Ya existe un empleado con ese nombre y apellido");
			} // if nombre apellido
		}// for

		if (employee.getBirthdate() == null ||
				Period.between(employee.getBirthdate(), LocalDate.now()).getYears() < 18) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST, "El empleado debe ser mayor de edad");
		} //if mayor de edad

		if (employee.getJob() == null || employee.getJob().getIdJob() == null) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST, "Debes indicar el ID del puesto (idJob)");
		} // if id job
		Jobs job = jobsRepository.findById(employee.getJob().getIdJob())
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "El puesto asignado no existe"));

		if (employee.getGender() == null || employee.getGender().getIdGender() == null) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST, "Debes indicar el ID del género (idGender)");
		} // if id genero
		Genders gender = gendersRepository.findById(employee.getGender().getIdGender())
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "El género especificado no existe"));

		employee.setIdEmploye(maxId + 1);
		employee.setNameEmploye(nuevoNombre);
		employee.setLastName(nuevoApellido);
		employee.setJob(job);
		employee.setGender(gender);

		return employeeRepository.save(employee);
	}// createEmployees
	
	@Transactional(readOnly = true)
	public List<Employee> getEmployeesByJob(Jobs jobRequest) {
		if (jobRequest == null || jobRequest.getNameJob() == null || jobRequest.getNameJob().trim().isEmpty()) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST, "Debes enviar el nombre del puesto (nameJob)");
		} // if

		String puestoBuscado = jobRequest.getNameJob().trim();
		
		List<Employee> todosLosEmpleados = showEmployees();
		List<Employee> filtrados = new ArrayList<>();

		for (Employee emp : todosLosEmpleados) {
			if (emp.getJob() != null &&
					emp.getJob().getNameJob() != null &&
					emp.getJob().getNameJob().trim().equalsIgnoreCase(puestoBuscado)) {
				filtrados.add(emp);
			} //if
		} //for

		return filtrados;
	} // getEmployeesByJob
}