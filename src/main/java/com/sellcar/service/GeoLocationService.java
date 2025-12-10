package com.sellcar.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sellcar.payload.LocationResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GeoLocationService {

    private final String API_KEY = "40bae83c19e23eb5fb26bfa3d3ca38dc";
    private final String URL = "http://api.ipstack.com/";

    public LocationResponseDto getLocation(String ipAddress) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String apiUrl = URL + ipAddress + "?access_key=" + API_KEY;
            ResponseEntity<String> response = restTemplate.getForEntity(apiUrl, String.class);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.getBody());

            String ip = root.path("ip").asText();
            String city = root.path("city").asText();
            String country = root.path("country_name").asText();
            double latitude = root.path("latitude").asDouble();
            double longitude = root.path("longitude").asDouble();
            return new LocationResponseDto(ip, city, country, latitude, longitude);

        } catch (Exception e) {
            return new LocationResponseDto(ipAddress, "Unknown", "Unknown", 0.0, 0.0);
        }
    }
}
