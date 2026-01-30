package com.example.coral.controllers.api;

import com.example.coral.dto.LoginRequest;
import com.example.coral.dto.LoginResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        if("edvinsacic@outlook.com".equals(loginRequest.getEmail()) && "edvin123".equals(loginRequest.getPassword())){
            return ResponseEntity.ok().body(new LoginResponse("Login successful", "21563257458965474586"));
        }
        else {
            return ResponseEntity.status(401).body(new LoginResponse("Invalid email or password", null));
        }
    }
}
