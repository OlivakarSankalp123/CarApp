package com.sellcar.repository;

import com.sellcar.entity.car.CarEvaluationPhoto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarEvaluationPhotoRepository extends JpaRepository<CarEvaluationPhoto, Long> {
}