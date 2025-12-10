package com.sellcar.service;

import com.sellcar.entity.User;
import com.sellcar.payload.APIResponse;
import com.sellcar.payload.ForgetPassword;
import com.sellcar.payload.LoginDto;
import com.sellcar.payload.UserDto;
import com.sellcar.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JWTService jwtService;
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JWTService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public APIResponse<String> signup(UserDto userDto) {
        APIResponse<String> response = new APIResponse<>();
        if(userRepository.existsByUsername(userDto.getUsername())){
            response.setMessage("Registration failed...");
            response.setStatus(500);
            response.setData("Username already use.");
            return response;
        }
        if(userRepository.existsByEmail(userDto.getEmail())){
            response.setMessage("Registration failed...");
            response.setStatus(500);
            response.setData("Email already use.");
            return response;
        }
        if(userRepository.existsByMobile(userDto.getMobile())){
            response.setMessage("Registration failed...");
            response.setStatus(500);
            response.setData("Mobile number already use.");
            return response;
        }
        String encode = passwordEncoder.encode(userDto.getPassword());
        User user = new User();
        BeanUtils.copyProperties(userDto,user);
        user.setRole(userDto.getRole());
        user.setPassword(encode);
        userRepository.save(user);
        response.setMessage("Registration Successfully...");
        response.setStatus(200);
        response.setData(userDto.getRole().substring(5).toUpperCase()+" has been register.");
        return response;
    }

    public APIResponse<String> signin(LoginDto loginDto) {
        APIResponse<String> response = new APIResponse<>();
        Optional<User> opUser = userRepository.findByUsername(loginDto.getUsername());
        if(opUser.isEmpty()){
            response.setMessage("Login Failed...");
            response.setStatus(500);
            response.setData("Invalid Username.");
            return response;
        }
        User user = opUser.get();
        if(BCrypt.checkpw(loginDto.getPassword(),user.getPassword())==false){
            response.setMessage("Login Failed...");
            response.setStatus(500);
            response.setData("Invalid Password.");
            return response;
        }
        response.setMessage("Login Successfully...");
        response.setStatus(200);
        response.setData(jwtService.genrateToken(user.getUsername()));
        return response;
    }

    public APIResponse<String> forgetPassword(String email, ForgetPassword forgetPassword) {
        APIResponse<String> response = new APIResponse<>();
        Optional<User> opUser = userRepository.findByEmail(email);
        if(opUser.isEmpty()){
            response.setMessage("EmailId not be found!...");
            response.setData("Please enter valid emailId");
            response.setStatus(500);
            return response;
        }
        User user = opUser.get();
        if(BCrypt.checkpw(forgetPassword.getOld_password(),user.getPassword())){

        }
        response.setMessage("Password Updated...");
        response.setData("Password is Updated Successfully");
        response.setStatus(200);
        return response;
    }
}
