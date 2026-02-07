package com.example.coral.service;

import com.example.coral.command.CreateUserCommand;
import com.example.coral.command.LoginUserCommand;
import com.example.coral.dto.LoginResponse;
import com.example.coral.dto.UserResponse;
import com.example.coral.entity.User;
import com.example.coral.entity.UserRole;
import com.example.coral.repository.UserRepository;
import com.example.coral.security.JwtTokenProvider;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthService(UserRepository userRepository,  PasswordEncoder passwordEncoder,  JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public LoginResponse login(LoginUserCommand loginUserCommand) throws ResponseStatusException {
        //Check if the user exists in DB
        userRepository.findByEmail(loginUserCommand.getEmail()).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password")
        );

        userRepository.findByEmail(loginUserCommand.getEmail()).
                ifPresent(user->{
                    if(!passwordEncoder.matches(loginUserCommand.getRawPassword(), user.getPassword())){
                        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
                    }
                });

        String token =  jwtTokenProvider.generateToken(loginUserCommand.getEmail());

        return new LoginResponse("Login successfully", token);

    }

    public UserResponse register(CreateUserCommand createUserCommand){
        userRepository.findByEmail(createUserCommand.getEmail())
                .ifPresent(
                        user-> {
                            throw new ResponseStatusException(
                                    HttpStatus.CONFLICT,
                                    "User with email " + createUserCommand.getEmail() + " already exists"
                            );
                        }
                );

        User user = new User(
                createUserCommand.getFirstName(),
                createUserCommand.getLastName(),
                createUserCommand.getEmail(),
                LocalDate.now(),
                UserRole.USER
        );

        user.setPassword(passwordEncoder.encode(createUserCommand.getRawPassword()));

        userRepository.save(user);

        return new UserResponse(user);
    }
}
