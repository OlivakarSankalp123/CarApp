package com.sellcar.repository;

import com.sellcar.entity.car.Km_Driven;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Km_DrivenRepository extends JpaRepository<Km_Driven, Long> {

  Km_Driven findBykms(String kmDriven);
}