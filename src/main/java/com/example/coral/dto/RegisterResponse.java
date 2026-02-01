package com.example.coral.dto;

import com.example.coral.entity.User;

public class RegisterResponse {
    private String message;
    private UserResponse user;

    public RegisterResponse(String message, UserResponse user) {
        this.message = message;
        this.user = user;
    }

    public String getMessage() {
        return message;
    }

    public UserResponse getUser() {
        return user;
    }
}
