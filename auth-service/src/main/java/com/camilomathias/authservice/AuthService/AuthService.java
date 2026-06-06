package com.camilomathias.authservice.AuthService;

import com.camilomathias.authservice.JWT.JwtService;
import com.camilomathias.authservice.DTOs.LoginRequest;
import com.camilomathias.authservice.DTOs.RegisterRequest;
import com.camilomathias.authservice.User.UserAuth;
import com.camilomathias.authservice.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository repository,
            PasswordEncoder encoder,
            JwtService jwtService
    ) {
        this.repository = repository;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest request){

        UserAuth user = new UserAuth();

        user.setUsername(request.username());

        user.setPassword(
                encoder.encode(
                        request.password()
                )
        );

        user.setRole("USER");

        repository.save(user);
    }

    public String login(LoginRequest request){

        UserAuth user = repository
                .findByUsername(
                        request.username()
                )
                .orElseThrow();

        if(!encoder.matches(
                request.password(),
                user.getPassword()
        )){
            throw new RuntimeException(
                    "Credenciales inválidas"
            );
        }

        return jwtService.generateToken(
                user.getUsername()
        );
    }
}
