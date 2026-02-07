package com.example.coral.command;

public class LoginUserCommand {
    private String email;
    private String rawPassword;

    public LoginUserCommand(String email, String password) {
        this.email = email;
        this.rawPassword = password;
    }

    public String getEmail() {
        return email;
    }

    public String getRawPassword() {
        return rawPassword;
    }
}
