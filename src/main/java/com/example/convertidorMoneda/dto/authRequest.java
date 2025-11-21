package com.example.convertidorMoneda.dto;

import jakarta.validation.constraints.NotBlank;

public record authRequest(
        @NotBlank(message = "username no puede estar vacío")
        String username,

        @NotBlank(message = "password no puede estar vacío")
        String password
) { }