package com.Empleados.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Empleados.Models.Jobs;

public interface JobsRepository extends JpaRepository<Jobs, Integer> {
	

} // interface JobsReposiroty
