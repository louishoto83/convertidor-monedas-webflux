package com.example.convertidorMoneda.controlador;

import com.example.convertidorMoneda.dto.conversionRequest;
import com.example.convertidorMoneda.dto.tipoCambioDto;
import com.example.convertidorMoneda.servicio.tipoCambioServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/exchange")
@RequiredArgsConstructor
public class tipoCambioControlador {
    private final tipoCambioServicio exchangeService;

    // ────────────────────────────────────────────────────────────────
    // 1. Registrar un tipo de cambio
    // ────────────────────────────────────────────────────────────────
    @PostMapping("/rate")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<tipoCambioDto> saveRate(@RequestBody tipoCambioDto dto,
                                          @RequestHeader("username") String username) {
        return exchangeService.saveRate(dto, username);
    }

    // ────────────────────────────────────────────────────────────────
    // 2. Actualizar un tipo de cambio existente
    // ────────────────────────────────────────────────────────────────
    @PutMapping("/rate/{id}")
    public Mono<tipoCambioDto> updateRate(@PathVariable Long id,
                                            @RequestBody tipoCambioDto dto,
                                            @RequestHeader("username") String username) {
        return exchangeService.updateRate(id, dto, username);
    }

    // ────────────────────────────────────────────────────────────────
    // 3. Listar todos los tipos de cambio
    // ────────────────────────────────────────────────────────────────
    @GetMapping("/rate")
    public Flux<tipoCambioDto> getAllRates() {
        return exchangeService.getAllRates();
    }

    // ────────────────────────────────────────────────────────────────
    // 4. Obtener un tipo de cambio por ID
    // ────────────────────────────────────────────────────────────────
    @GetMapping("/rate/{id}")
    public Mono<tipoCambioDto> getRateById(@PathVariable Long id) {
        return exchangeService.getRateById(id);
    }

    // ────────────────────────────────────────────────────────────────
    // 5. Realizar conversión de moneda
    // ────────────────────────────────────────────────────────────────
    @PostMapping("/convert")
    public Mono<Double> convert(@RequestBody conversionRequest request,
                                @RequestHeader("username") String username) {
        return exchangeService.convert(request, username);
    }
}
}
