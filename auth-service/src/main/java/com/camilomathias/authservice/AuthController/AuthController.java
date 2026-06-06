package com.camilomathias.authservice.AuthController;

import com.camilomathias.authservice.DTOs.*;
import com.camilomathias.authservice.AuthService.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request
    ){
        service.register(request);

        return "Usuario registrado";
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request
    ){
        String token = service.login(request);

        return new AuthResponse(token);
    }

    @GetMapping("/me")
    public String me(){
        return "JWT válido";
    }
}

