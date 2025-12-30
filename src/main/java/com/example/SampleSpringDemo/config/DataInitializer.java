package com.example.SampleSpringDemo.config;

import com.example.SampleSpringDemo.model.Role;
import com.example.SampleSpringDemo.repo.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Autowired
    RoleRepo roleRepo;

    @Bean
    CommandLineRunner init(RoleRepo roleRepo) {
        return args -> {
            roleRepo.deleteAll();
            Role role = new Role();
            role.setName("ROLE_USER");
            roleRepo.save(role);

            Role role2 = new Role();
            role2.setName("ROLE_ADMIN");
            roleRepo.save(role2);

            System.out.println("role has been initialized");
        };
    }
}
