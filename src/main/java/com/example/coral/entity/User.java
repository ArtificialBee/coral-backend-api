package com.example.coral.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private String password;

    private LocalDate created_at;

    @Enumerated(EnumType.STRING)
    private UserRole role = UserRole.USER;

    public User(){}

    public User(String first_name, String lastName, String email, LocalDate created_at, UserRole role) {
        this.firstName = first_name;
        this.lastName = lastName;
        this.email = email;
        this.created_at = created_at;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getCreated_at() {
        return created_at;
    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserRole getRole() {
        return role;
    }
    public void setRole(UserRole role) {
        this.role = role;
    }
}
