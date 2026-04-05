package com.saikiran.financedashboard.auth.controller;

import com.saikiran.financedashboard.auth.mapper.UserMapper;
import com.saikiran.financedashboard.auth.model.User;
import com.saikiran.financedashboard.auth.requestdto.RegisterRequest;
import com.saikiran.financedashboard.auth.responsedto.AuthResponse;
import com.saikiran.financedashboard.auth.responsedto.RegisterResponse;
import com.saikiran.financedashboard.auth.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;
   private UserMapper userMapper;


    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest body){

        User user = userMapper.toEntity(body);

        RegisterResponse response = userService.registerUser(user);
        response.setMessage("user successfully register");
        System.out.println("🔥 REGISTER API HIT");

        return response;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody User user){

        return userService.verify(user);
    }
}