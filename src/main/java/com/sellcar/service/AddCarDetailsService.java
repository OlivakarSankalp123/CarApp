package com.sellcar.service; 
import com.sellcar.entity.car.*;
import com.sellcar.payload.APIResponse;
import com.sellcar.payload.CarDto;
import com.sellcar.repository.*;
import org.springframework.stereotype.Service;

@Service
public class AddCarDetailsService {

    private final CarRepository carRepository;
    private final BrandRepository brandRepository;
    private final ModelRepository modelRepository;
    private final FuelTypeRepository fuelTypeRepository;
    private final Km_DrivenRepository km_DrivenRepository;
    private final TransmissionRepository transmissionRepository;
    private final YearRepository yearRepository;

    public AddCarDetailsService(CarRepository carRepository,
                                BrandRepository brandRepository,
                                ModelRepository modelRepository,
                                FuelTypeRepository fuelTypeRepository,
                                Km_DrivenRepository km_DrivenRepository,
                                TransmissionRepository transmissionRepository,
                                YearRepository yearRepository) {
        this.carRepository = carRepository;
        this.brandRepository = brandRepository;
        this.modelRepository = modelRepository;
        this.fuelTypeRepository = fuelTypeRepository;
        this.km_DrivenRepository = km_DrivenRepository;
        this.transmissionRepository = transmissionRepository;
        this.yearRepository = yearRepository;
    }

    public APIResponse<String> addCarDetails(CarDto carDto) {
        APIResponse<String> response = new APIResponse<>();
        Brand brand = brandRepository.findByName(carDto.getBrand());
        if(brand==null){
            brand = new Brand();
            brand.setName(carDto.getBrand());
            brandRepository.save(brand);
        }
        Model model = modelRepository.findByName(carDto.getModel());
        if(model==null){
            model = new Model();
            model.setName(carDto.getModel());
            modelRepository.save(model);
        }
        Transmission transmission = transmissionRepository.findByType(carDto.getTransmissionType());
        if(transmission==null){
            transmission = new Transmission();
            transmission.setType(carDto.getTransmissionType());
            transmissionRepository.save(transmission);
        }
        FuelType fuelType = fuelTypeRepository.findByType(carDto.getFuelType());
        if(fuelType==null){
            fuelType = new FuelType();
            fuelType.setType(carDto.getFuelType());
            fuelTypeRepository.save(fuelType);
        }
        Year year = yearRepository.findByYear(carDto.getYear());
        if(year==null){
            year = new Year();
            year.setYear(carDto.getYear());
            yearRepository.save(year);
        }
        Km_Driven kmDriven = km_DrivenRepository.findBykms(carDto.getKm_driven());
        if(kmDriven==null){
            kmDriven = new Km_Driven();
            kmDriven.setKms(carDto.getKm_driven());
            km_DrivenRepository.save(kmDriven);
        }
        Car car = new Car();
        car.setBrand(brand);
        car.setModel(model);
        car.setFuelType(fuelType);
        car.setYear(year);
        car.setKm_Driven(kmDriven);
        car.setTransmission(transmission);
        Car savedCar = carRepository.save(car);
        if(savedCar==null){
            response.setMessage("Car Details not be saved.");
            response.setStatus(500);
            response.setData("Car details not be registered");
            return response;
        }
        response.setMessage("Car Details saved.");
        response.setStatus(200);
        response.setData("Car details registered");
        return response;
    }
}
