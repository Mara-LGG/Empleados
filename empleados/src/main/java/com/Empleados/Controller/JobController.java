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

import com.Empleados.Models.Jobs;
import com.Empleados.Services.JobService;

@RestController
@RequestMapping(path = "job")
@CrossOrigin
public class JobController {

	@Autowired
	private JobService jobService;
	
	// http://localhost:9000/job/show
	@GetMapping(path = "/show")
	public List<Jobs>showJobs(){
		return jobService.showJobs();
	} // show
	
	// http://localhost:9000/job/create
	@PostMapping(path = "/create")
	public ResponseEntity<Jobs>createJob(@RequestBody Jobs job){
		Jobs creado = jobService.createJob(job);
		return ResponseEntity.status(HttpStatus.CREATED).body(creado);
	} // create
	
} // class JobController
