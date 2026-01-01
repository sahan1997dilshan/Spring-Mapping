package com.example.SampleSpringDemo.service;

import com.example.SampleSpringDemo.model.User;
import com.example.SampleSpringDemo.repo.UserRegRepo;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private UserRegRepo userRegRepo;

    public CustomUserDetailsService(UserRegRepo userRegRepo) {
        this.userRegRepo = userRegRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRegRepo.findByusername(username)
                .orElseThrow(()->
                                new UsernameNotFoundException("User not found")
                        );
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.getRoles().stream()
                        .map(role -> new SimpleGrantedAuthority(role.getName()))
                        .toList()
        );

    }
}
