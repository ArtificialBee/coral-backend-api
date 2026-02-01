package com.example.coral.service;

import com.example.coral.dto.RegisterRequest;
import com.example.coral.entity.User;
import com.example.coral.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(RegisterRequest registerRequest){
        userRepository.findByEmail(registerRequest.getEmail())
                .ifPresent(
                        user-> {throw new RuntimeException("Email already in use");}
                );

        User user = new User(
                registerRequest.getFirstName(),
                registerRequest.getLastName(),
                registerRequest.getEmail(),
                registerRequest.getPassword(),
                LocalDate.now()
        );

        return userRepository.save(user);
    }
}
