package com.example.coral.dto;

import com.example.coral.entity.User;

import java.time.LocalDate;

public class UserResponse {
    private Long id;
    private String first_name;
    private String last_name;
    private String email;
    private LocalDate account_created;

    public UserResponse(User user) {
        this.id = user.getId();
        this.first_name = user.getFirstName();
        this.last_name = user.getLastName();
        this.email = user.getEmail();
        this.account_created = user.getCreated_at();
    }

    public Long getId() {
        return id;
    }

    public String getFirst_name() {
        return first_name;
    }
    public String getLast_name() {
        return last_name;
    }
    public String getEmail() {
        return email;
    }
    public LocalDate getAccount_created() {
        return account_created;
    }
}
