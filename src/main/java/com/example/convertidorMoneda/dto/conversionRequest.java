package com.example.convertidorMoneda.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record conversionRequest(
        @NotNull(message = "monto es requerido")
        @DecimalMin(value = "0.0", inclusive = false, message = "monto debe ser mayor que 0")
        BigDecimal amount,

        @NotBlank(message = "fromCurrency no puede estar vacío")
        String fromCurrency,

        @NotBlank(message = "toCurrency no puede estar vacío")
        String toCurrency
) { }