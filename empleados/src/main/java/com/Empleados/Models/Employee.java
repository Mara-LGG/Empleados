package com.Empleados.Models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import jakarta.persistence.FetchType;

@Entity
@Table(name="EMPLOYEES")
@Data
public class Employee {
	
	@Id
	@Column(name="ID_EMPLOYE")
	private Integer idEmploye;
	
	@Column(name="NAME")
	private String nameEmploye;
	
	@Column(name="LAST_NAME")
	private String lastName;
	
	@Column(name="BIRTHDATE")
	private LocalDate birthdate;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ID_GENDER")
	private Genders gender;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ID_JOB")
	private Jobs job;
	
	@OneToMany(mappedBy = "employe", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<EmployeeWorkedHours> list = new ArrayList<>();

} // class Employee
