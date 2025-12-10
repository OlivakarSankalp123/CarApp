package com.sellcar.controller;

import com.sellcar.entity.car.Car;
import com.sellcar.entity.car.CarDetailEvaluation;
import com.sellcar.entity.car.CarEvaluationPhoto;
import com.sellcar.entity.car.CarImage;
import com.sellcar.repository.CarDetailEvaluationRepository;
import com.sellcar.repository.CarEvaluationPhotoRepository;
import com.sellcar.repository.CarImageRepository;
import com.sellcar.repository.CarRepository;
import com.sellcar.service.BucketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("api/v1/actual-car-photos")
public class ActualCarPhotosController {

    private BucketService bucketService;
    private CarImageRepository carImageRepository;
    private CarRepository carRepository;
    private final CarEvaluationPhotoRepository carEvaluationPhotoRepository;
    private final CarDetailEvaluationRepository carDetailEvaluationRepository;

    public ActualCarPhotosController(BucketService bucketService, CarImageRepository carImageRepository, CarRepository carRepository,
                                     CarEvaluationPhotoRepository carEvaluationPhotoRepository,
                                     CarDetailEvaluationRepository carDetailEvaluationRepository) {
        this.bucketService = bucketService;
        this.carEvaluationPhotoRepository = carEvaluationPhotoRepository;
        this.carDetailEvaluationRepository = carDetailEvaluationRepository;
    }

    @PostMapping()
    public ResponseEntity<String> uploadCarPhotos(@RequestParam List<MultipartFile> files,
                                                    @PathVariable String bucketName,
                                                    @PathVariable long carId) throws IOException {
        for(MultipartFile file:files){
            String url = bucketService.uploadFile(file, bucketName);
            CarDetailEvaluation carDetailEvaluation = carDetailEvaluationRepository.findById(carId).get();
            if (carDetailEvaluation == null) {
                return new ResponseEntity<>("No car Found", HttpStatus.NOT_FOUND);
            }
            CarEvaluationPhoto evaluationPhoto = new CarEvaluationPhoto();
            evaluationPhoto.setPhotoURL(url);
            evaluationPhoto.setCarDetailEvaluation(carDetailEvaluation);
            carEvaluationPhotoRepository.save(evaluationPhoto);
            return new ResponseEntity<>("Car Images Uploaded Successfully.", HttpStatus.OK);
        }
        return new ResponseEntity<>("Car Images upload unsuccessfully.",HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
