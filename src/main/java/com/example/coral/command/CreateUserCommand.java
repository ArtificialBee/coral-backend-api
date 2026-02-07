package com.example.coral.command;

public class CreateUserCommand {
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String rawPassword;

    public CreateUserCommand(String firstName, String lastName, String email, String rawPassword) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.rawPassword = rawPassword;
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
    public String getRawPassword() {
        return rawPassword;
    }
}
