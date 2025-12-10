package com.sellcar.controller;

import com.sellcar.entity.car.Brand;
import com.sellcar.repository.BrandRepository;
import com.sellcar.service.BulkCarUploadService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("api/v1/brand/bulk-upload")
public class BulkCarDetailsUploadController {

    private BulkCarUploadService bulkCarUploadService;
    private final BrandRepository brandRepository;

    public BulkCarDetailsUploadController(BulkCarUploadService carUploadService,
                                          BrandRepository brandRepository) {
        this.bulkCarUploadService = carUploadService;
        this.brandRepository = brandRepository;
    }

    public String uploadExcelFile(@RequestParam("filePath") String filePath){
        try{
            List<Brand> brandList = bulkCarUploadService.readExcel(filePath);
            brandRepository.saveAll(brandList);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
        return "Uploaded";
    }
}
