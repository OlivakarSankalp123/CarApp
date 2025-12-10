package com.sellcar.controller;

import com.sellcar.entity.car.Car;
import com.sellcar.entity.car.CarImage;
import com.sellcar.repository.CarImageRepository;
import com.sellcar.repository.CarRepository;
import com.sellcar.service.BucketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/images")
public class ImageController {

    @Autowired
    private BucketService bucketService;
    @Autowired
    private CarImageRepository carImageRepository;
    @Autowired
    private CarRepository carRepository;

    @PostMapping(path = "/upload/file/{bucketName}/car/{carId}",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadCarPhotos(@RequestParam MultipartFile[] file, @PathVariable String bucketName,@PathVariable long carId) throws IOException {
        for(MultipartFile files:file) {
            String url = bucketService.uploadFile(files, bucketName);
            Car car = carRepository.findById(carId).get();
            if (car == null) {
                return new ResponseEntity<>("No car Found", HttpStatus.NOT_FOUND);
            }
            CarImage carImage = new CarImage();
            carImage.setUrl(url);
            carImage.setCar(car);
            carImageRepository.save(carImage);
            return new ResponseEntity<>("Car Images Uploaded Successfully.", HttpStatus.OK);
        }
        return new ResponseEntity<>("Car Image,s upload unsuccessfully.",HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
