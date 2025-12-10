package com.sellcar.controller;

import com.sellcar.payload.APIResponse;
import com.sellcar.payload.CarDto;
import com.sellcar.service.AddCarDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/cars")
public class AddCarDetailsController {

    @Autowired
    private AddCarDetailsService carDetailsService;

    @PostMapping("/add-cars")
    public APIResponse<String> addCars(@RequestBody CarDto carDto){
        APIResponse<String> response = carDetailsService.addCarDetails(carDto);
        return response;
    }
}
