package com.sellcar.controller;

import com.sellcar.payload.LocationResponseDto;
import com.sellcar.service.GeoLocationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
public class LocationController {

    @Autowired
    private GeoLocationService geoLocationService;

    @GetMapping
    public LocationResponseDto getLocation(HttpServletRequest request) {
        String clientIP = getClientIP(request);
        System.out.println(clientIP);
        return geoLocationService.getLocation(clientIP);

    }

    private String getClientIP(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        String ip = (xForwardedFor != null && !xForwardedFor.isEmpty())
                ? xForwardedFor.split(",")[0]
                : request.getRemoteAddr();
        if ("0:0:0:0:0:0:0:1".equals(ip) || "127.0.0.1".equals(ip)) {
            ip = "117.254.225.242"; // Replace with any real public IP
        }
        return ip;
    }

}
