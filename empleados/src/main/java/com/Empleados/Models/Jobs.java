package com.Empleados.Models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="JOBS")
@Data
public class Jobs {
		
		@Id
		@Column(name="ID_JOB")
		private Integer idJob;
		
		@Column(name="NAME")
		private String nameJob;
		
		@Column(name="SALARY")
		private BigDecimal salary;
		
		@OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
		@JsonIgnore
		private List<Employee> lista = new ArrayList<>();
	
} // class Jobs
