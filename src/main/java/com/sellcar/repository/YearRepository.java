package com.sellcar.repository;

import com.sellcar.entity.car.Year;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface YearRepository extends JpaRepository<Year, Long> {

  Year findByYear(String year);
}