package com.example.convertidorMoneda.repositorio;

import com.example.convertidorMoneda.modelo.tipoCambio;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface tipoCambioRepo extends ReactiveCrudRepository<tipoCambio, Long> {
    Mono<tipoCambio> findByFromCurrencyAndToCurrency(String from, String to);
}
