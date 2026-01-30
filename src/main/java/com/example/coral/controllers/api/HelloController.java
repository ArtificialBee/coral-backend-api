package com.example.coral.controllers.api;

import com.example.coral.dto.HelloResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public ResponseEntity<HelloResponse> hello(){
        return ResponseEntity.ok().body(new HelloResponse("Hello worldddd", "22-05-2023"));
    }
}
