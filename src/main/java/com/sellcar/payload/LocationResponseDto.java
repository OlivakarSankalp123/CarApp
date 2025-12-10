package com.sellcar.payload;

public class LocationResponseDto {
    private String ip;
    private String city;
    private String country;
    private Double latitude;
    private Double longitude;
    private String mapUrl;

    public LocationResponseDto(String ip, String city, String country, Double latitude, Double longitude) {
        this.ip = ip;
        this.city = city;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
        this.mapUrl = generateMapUrl(latitude, longitude);
    }

    private String generateMapUrl(Double latitude, Double longitude) {
        return "https://www.google.com/maps?q=" + latitude + "," + longitude;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getMapUrl() {
        return mapUrl;
    }

    public void setMapUrl(String mapUrl) {
        this.mapUrl = mapUrl;
    }
}
