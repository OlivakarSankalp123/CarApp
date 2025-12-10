package com.sellcar.repository;

import com.sellcar.entity.Area;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AreaRepository extends JpaRepository<Area, Long> {

  List<Area> findByPincode(Long pincode);
}