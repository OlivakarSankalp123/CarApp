package com.sellcar.repository;

import com.sellcar.entity.car.Model;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ModelRepository extends JpaRepository<Model, Long> {

  Model findByName(String model);
}