package com.example.coral.controllers.api;

import com.example.coral.command.CreateUserCommand;
import com.example.coral.command.LoginUserCommand;
import com.example.coral.dto.*;
import com.example.coral.entity.User;
import com.example.coral.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        //Additional login logic

        //Mapping login request to the login command for service
        LoginUserCommand loginUserCommand = new LoginUserCommand(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );

        LoginResponse loginResponse = authService.login(loginUserCommand);

        return ResponseEntity.ok().body(loginResponse);

    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest registerRequest){
        //Check are the passwords match
        if(!registerRequest.getPassword().equals(registerRequest.getConfirmPassword())){
            return ResponseEntity.status(401).body(new RegisterResponse("Passwords do not match", null));
        }

        //Create a data for new user
        CreateUserCommand createUserCommand = new CreateUserCommand(
                registerRequest.getFirstName(),
                registerRequest.getLastName(),
                registerRequest.getEmail(),
                registerRequest.getPassword()
        );

        //Send data to the authService
        UserResponse savedUser = authService.register(createUserCommand);


        //Response to API
        return ResponseEntity.ok().body(new RegisterResponse("User sucessfully added", savedUser));
    }
}
