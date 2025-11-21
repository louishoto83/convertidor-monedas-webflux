package com.example.convertidorMoneda.dto;

import java.time.Instant;

public record authResponse(
        String token,
        Instant expiresAt
) { }