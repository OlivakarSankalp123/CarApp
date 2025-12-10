package com.sellcar.controller;

import com.sellcar.entity.car.Car;
import com.sellcar.payload.APIResponse;
import com.sellcar.service.SearchCarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/car")
public class SearchCarController {

    @Autowired
    private SearchCarService searchCarService;

    @GetMapping("/search-cars")
    public ResponseEntity<APIResponse<List<Car>>> searchCar(@RequestParam String features){
        APIResponse<List<Car>> response = searchCarService.searchCarByFeatures(features);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }
}
