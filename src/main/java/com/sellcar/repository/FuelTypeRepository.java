package com.sellcar.repository;

import com.sellcar.entity.car.FuelType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FuelTypeRepository extends JpaRepository<FuelType, Long> {

  FuelType findByType(String fuelType);
}