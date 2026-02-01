package com.example.coral.dto;

import java.sql.Date;
import java.time.LocalDate;

public class UserResponse {
    private Long id;
    private String first_name;
    private String last_name;
    private String email;
    private LocalDate account_created;

    public UserResponse(Long id, String first_name, String last_name, String email, LocalDate account_created) {
        this.id = id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
        this.account_created = account_created;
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
