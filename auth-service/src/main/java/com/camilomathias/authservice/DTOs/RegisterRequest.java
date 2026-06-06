package com.camilomathias.authservice.DTOs;

public record RegisterRequest(
        String username,
        String password
) {}
