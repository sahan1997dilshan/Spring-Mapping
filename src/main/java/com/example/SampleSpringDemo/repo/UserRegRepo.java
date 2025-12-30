package com.example.SampleSpringDemo.repo;

import com.example.SampleSpringDemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRegRepo extends JpaRepository<User,Long> {
    boolean existsByusername(String username);
}
