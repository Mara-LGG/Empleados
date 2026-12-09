package com.Empleados.Models;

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
@Table(name = "GENDERS")
@Data
public class Genders {
	
	@Id
	@Column(name="ID_GENDER")
	private Integer idGender;
	
	@Column(name="NAME")
	private String nameGender;
	
	@OneToMany(mappedBy = "gender", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Employee> lista = new ArrayList<>();
	

} // class Genders
