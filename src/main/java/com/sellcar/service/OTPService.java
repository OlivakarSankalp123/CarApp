package com.sellcar.service;

import com.sellcar.entity.User;
import com.sellcar.payload.APIResponse;
import com.sellcar.payload.OTPDetails;
import com.sellcar.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class OTPService {

    private static final Map<String, OTPDetails> otpStorage = new HashMap<>();
    private final int OTP_EXPIRY = 5;
    private final UserRepository userRepository;
    private JWTService jwtService;
    private SMSService smsService;

    public OTPService(UserRepository userRepository, JWTService jwtService, SMSService smsService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.smsService = smsService;
    }

    public APIResponse<String> genrateOTP(String mobileNumber) {
        APIResponse<String> response = new APIResponse<>();
        if(userRepository.existsByMobile(mobileNumber)) {
            String otp = String.format("%06d", new Random().nextInt(999999));
            OTPDetails otpDetails = new OTPDetails(otp, System.currentTimeMillis());
            otpStorage.put(mobileNumber, otpDetails);
            response.setMessage("OTP send successfully.");
            response.setStatus(200);
            response.setData("OTP send on 8767516781 mobile number.");
            smsService.sendSMS("+918767516781","Your one time "+otp+" to login CARVANA application.");
            return response;
        }
        response.setMessage("OTP Send unsuccessfully.");
        response.setStatus(500);
        response.setData("Mobile Number is Invalid.");
        return response;
    }

    public APIResponse<String> validateOTP(String mobileNumber, String otp) {
        APIResponse<String> response = new APIResponse<>();
        Optional<User> opUser = userRepository.findByMobile(mobileNumber);
        if(opUser.isEmpty()){
            response.setMessage("Mobile number is Invalid");
            response.setStatus(500);
            response.setData("Please enter registered mobile number.");
            return response;
        }
        User user = opUser.get();
        OTPDetails otpDetails = otpStorage.get(mobileNumber);
        if(mobileNumber==null){
            response.setMessage("OTP not be verified.");
            response.setStatus(500);
            response.setData("Mobile number is invalid.");
            return response;
        }
        long current_Time = System.currentTimeMillis();
        long otpExpiryTime = otpDetails.getTimeStamp();
        long differnceTime = TimeUnit.MILLISECONDS.toMinutes(current_Time-otpExpiryTime);
        if(differnceTime>OTP_EXPIRY){
            otpStorage.remove(mobileNumber,otpDetails);
            response.setMessage("OTP not be verified.");
            response.setStatus(500);
            response.setData("OTP Time is expired.");
            return response;
        }
        if(otpDetails.getOtp().equals(otp)==false){
            response.setMessage("Login Failed");
            response.setStatus(500);
            response.setData("OTP is Invalid.");
            return response;
        }
        response.setMessage("OTP verified.");
        response.setStatus(200);
        response.setData(jwtService.genrateToken(user.getUsername()));
        return response;
    }
}
