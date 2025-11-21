package com.example.convertidorMoneda.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record tipoCambioDto(
        Long id,

        @NotBlank(message = "fromCurrency no puede estar vacío")
        String fromCurrency,

        @NotBlank(message = "toCurrency no puede estar vacío")
        String toCurrency,

        @NotNull(message = "rate es requerido")
        @DecimalMin(value = "0.0000001", inclusive = true, message = "rate debe ser mayor que 0")
        BigDecimal rate
) {

}