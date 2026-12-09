package com.Empleados.Models;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import jakarta.persistence.FetchType;

@Entity
@Table(name="EMPLOYEE_WORKED_HOURS")
@Data
public class EmployeeWorkedHours {
	
	@Id
	@Column(name="ID_EWH")
	private Integer idEwh;
	
	@Column(name="WORKED_HOURS")
	private BigDecimal workedHours;
	
	@Column(name="WORKED_DATE")
	private LocalDate workedDate;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="ID_EMPLOYE")
	private Employee employe;

} // class EmployeeWorkedHours
