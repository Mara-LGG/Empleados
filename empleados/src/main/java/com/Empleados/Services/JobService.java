package com.Empleados.Services;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.Empleados.Models.Jobs;
import com.Empleados.Repository.JobsRepository;

@Service
public class JobService {

	@Autowired
	private JobsRepository jobsRepository;
	
	@Transactional(readOnly=true)
	public List<Jobs> showJobs(){
		return jobsRepository.findAll();
	} // showJobs
	
	@Transactional
	public Jobs createJob(Jobs job){
		List<Jobs> todosLosEmpleos = jobsRepository.findAll();
		int maxId = 0;
		
		for (Jobs p : todosLosEmpleos) {
		    if (p.getIdJob() != null && p.getIdJob() > maxId) {
		        maxId = p.getIdJob();
		    }//if
		    
		    if(job.getNameJob().equals(job.getNameJob())) {
		    	throw new ResponseStatusException(
		    			HttpStatus.CONFLICT, "Ese puesto ya existe");
		    } // if nombre del puesto
		}//for

		if (job.getNameJob() == null || job.getNameJob().trim().isEmpty()) {
		    throw new ResponseStatusException(
		            HttpStatus.BAD_REQUEST, "El nombre del puesto es obligatorio");
		} // if nombre
		

		if (job.getSalary() == null || job.getSalary().compareTo(BigDecimal.ZERO) <= 0) {
		    throw new ResponseStatusException(
		            HttpStatus.BAD_REQUEST, "El salario debe ser mayor a cero");
		} // if salario 

		String nombreLimpio = job.getNameJob().trim();
		BigDecimal salario = job.getSalary();
		
		job.setIdJob(maxId + 1);
		job.setNameJob(nombreLimpio);
		job.setSalary(salario);
		
		return jobsRepository.save(job);
	} // create job
	
} // class JobService
