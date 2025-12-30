package com.example.SampleSpringDemo.service;

import com.example.SampleSpringDemo.dto.RegisterRequest;
import com.example.SampleSpringDemo.model.Role;
import com.example.SampleSpringDemo.model.User;
import com.example.SampleSpringDemo.repo.RoleRepo;
import com.example.SampleSpringDemo.repo.UserRegRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class UserService {
    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    UserRegRepo userRegRepo;

    @Autowired
    RoleRepo roleRepo;

    public void registerUser(RegisterRequest registerRequest) {
        String username = registerRequest.getUsername();
        String password = registerRequest.getPassword();

        if (username == null || password == null) {
            throw new IllegalArgumentException("Username or password is null");
        }else {
            if(userRegRepo.existsByusername(username)){
                throw new IllegalArgumentException("Username already exists");
            }


                Role userRole = roleRepo.findAllByName("ROLE_USER").orElseThrow(() -> new RuntimeException("ROLE_USER not found"));

                User user=new User();
                user.setUsername(username);
                user.setPassword(passwordEncoder.encode(password));
                user.setRoles(Set.of(userRole));

                userRegRepo.save(user);


        }
    }
}
