package com.mustafa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mustafa.model.SaledCar;

public interface SaledCarRepository extends JpaRepository<SaledCar, Long>{

}
