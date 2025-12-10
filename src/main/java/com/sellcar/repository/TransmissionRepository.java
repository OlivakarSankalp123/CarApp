package com.sellcar.repository;

import com.sellcar.entity.car.Transmission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransmissionRepository extends JpaRepository<Transmission, Long> {

  Transmission findByType(String transmissionType);
}