package com.sellcar.service;

import com.sellcar.entity.car.Brand;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class BulkCarUploadService {

    public List<Brand> readExcel(String filePath) throws IOException {

        List<Brand> brandList = new ArrayList<>();
        FileInputStream fis = new FileInputStream(new File(filePath));
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);
        Iterator<Row> rowIterator = sheet.iterator();
        if(rowIterator.hasNext()){
            rowIterator.next();
        }
        while (rowIterator.hasNext()){
            Row row = rowIterator.next();
            Brand brand = new Brand();
            brand.setId((long)row.getCell(0).getNumericCellValue());
            brand.setName(row.getCell(1).getStringCellValue());
            brandList.add(brand);
        }
        workbook.close();
        fis.close();
        return brandList;
    }
}
