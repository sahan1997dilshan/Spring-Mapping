package com.example.SampleSpringDemo.controller;

import com.example.SampleSpringDemo.dto.RegisterRequest;
import com.example.SampleSpringDemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping(path = "api/v1/user")
public class UserRegister {

    @Autowired
    UserService userService;

    @PostMapping(path = "/register")
    public ResponseEntity<String> registerUser(@RequestBody RegisterRequest registration) {
        userService.registerUser(registration);
        return ResponseEntity.ok("User registered successfully");
    }


}
