package com.sellcar.service;

import com.sellcar.entity.car.Car;
import com.sellcar.payload.APIResponse;
import com.sellcar.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SearchCarService {

    private final CarRepository carRepository;

    public SearchCarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public APIResponse<List<Car>> searchCarByFeatures(String features) {
        APIResponse<List<Car>> response = new APIResponse<>();
        List<Car> cars = carRepository.findCars(features);
        if(cars.isEmpty()){
            response.setMessage("Records not found.");
            response.setStatus(500);
            return response;
        }
        response.setMessage("Records are found.");
        response.setStatus(200);
        response.setData(cars);
        return response;
    }
}
