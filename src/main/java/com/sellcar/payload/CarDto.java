package com.sellcar.payload;

public class CarDto {

    private String brand;
    private String model;
    private String transmissionType;
    private String fuelType;
    private String km_driven;
    private String year;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getTransmissionType() {
        return transmissionType;
    }

    public void setTransmissionType(String transmissionType) {
        this.transmissionType = transmissionType;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getKm_driven() {
        return km_driven;
    }

    public void setKm_driven(String km_driven) {
        this.km_driven = km_driven;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }
}
