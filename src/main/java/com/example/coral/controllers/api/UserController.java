package com.example.coral.controllers.api;

import com.example.coral.dto.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Date;
import java.time.LocalDate;

@RestController
public class UserController {

    @GetMapping("/user/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        return ResponseEntity.ok().body(new UserResponse(id, "Edvin", "Sacic", "edvinsacic@outlook.com", LocalDate.of(2023, 10, 22)));
    }
}
