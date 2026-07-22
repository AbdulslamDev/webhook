package com.example.webhook.dto;

public record LoginResponse(

        String accessToken,
        String refreshToken,
        long expiresIn
        ) { }
