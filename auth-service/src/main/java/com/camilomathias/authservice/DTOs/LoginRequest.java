package com.camilomathias.authservice.DTOs;

public record LoginRequest(
        String username,
        String password
) {}
