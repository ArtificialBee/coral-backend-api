package com.example.coral.controllers.api;

import com.example.coral.dto.*;
import com.example.coral.entity.User;
import com.example.coral.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        if("edvinsacic@outlook.com".equals(loginRequest.getEmail()) && "edvin123".equals(loginRequest.getPassword())){
            return ResponseEntity.ok().body(new LoginResponse("Login successful", "21563257458965474586"));
        }
        else {
            return ResponseEntity.status(401).body(new LoginResponse("Invalid email or password", null));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest registerRequest){
        User savedUser = authService.register(registerRequest);
        UserResponse userResponse = new UserResponse(
                savedUser.getId(),
                savedUser.getFirst_name(),
                savedUser.getLast_name(),
                savedUser.getEmail(),
                savedUser.getCreated_at()
        );
        return ResponseEntity.ok().body(new RegisterResponse("User sucessfully added", userResponse));
    }
}
