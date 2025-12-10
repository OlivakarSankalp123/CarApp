package com.sellcar.repository;

import com.sellcar.entity.car.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
  @Query("Select c from Car c "+
  "Join c.brand b "+
  "Join c.model m "+
  "Join c.fuelType f "+
  "Join c.transmission t "+
  "Join c.year y "+
  "where b.name=:features or m.name=:features or f.type=:features or t.type=:features or y.year=:features ")
  List<Car> findCars(@Param("features") String features);
}