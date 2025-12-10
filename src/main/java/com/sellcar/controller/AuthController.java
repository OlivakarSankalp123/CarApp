package com.sellcar.controller;
import com.sellcar.payload.APIResponse;
import com.sellcar.payload.ForgetPassword;
import com.sellcar.payload.LoginDto;
import com.sellcar.payload.UserDto;
import com.sellcar.service.AuthService;
import com.sellcar.service.OTPService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private OTPService otpService;

    @PostMapping("/user-signup")
    private ResponseEntity<APIResponse<String>> user_signup(@RequestBody UserDto userDto){
        userDto.setRole("ROLE_USER");
        APIResponse<String> response = authService.signup(userDto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }

    @PostMapping("/contentManager-signup")
    private ResponseEntity<APIResponse<String>> contentManager_signup(@RequestBody UserDto userDto){
        userDto.setRole("ROLE_CONTENTMANAGER");
        APIResponse<String> response = authService.signup(userDto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }

    @PostMapping("/blogManager-signup")
    private ResponseEntity<APIResponse<String>> blogManager_signup(@RequestBody UserDto userDto){
        userDto.setRole("ROLE_BLOGMANAGER");
        APIResponse<String> response = authService.signup(userDto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }

    @PostMapping("/signin")
    public ResponseEntity<APIResponse<String>> signin(@RequestBody LoginDto loginDto){
        APIResponse<String> response = authService.signin(loginDto);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getStatus()));
    }

    @GetMapping("/login-otp")
    public APIResponse<String> loginWithOTP(@RequestParam String mobileNumber){
        APIResponse<String> response = otpService.genrateOTP(mobileNumber);
        return response;
    }

    @PostMapping("/validate-otp")
    public APIResponse<String> validateOTP(@RequestParam String mobileNumber,@RequestParam String otp) {
        APIResponse<String> response = otpService.validateOTP(mobileNumber, otp);
        return response;
    }

    @PostMapping("/forget-password")
    public APIResponse<String> forgetPassword(@RequestParam String email, ForgetPassword forgetPassword){
        APIResponse<String> response = authService.forgetPassword(email, forgetPassword);
        return response;
    }
}
