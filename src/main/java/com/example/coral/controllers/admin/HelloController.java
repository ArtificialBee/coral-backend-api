package com.example.coral.controllers.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/")
public class HelloController {

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, String>> dashboard() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Welcome to Coral Admin panel");
        response.put("status", "Access approved - Valid token");
        return ResponseEntity.ok().body(response);
    }
}
