package com.example.convertidorMoneda.repositorio;

import com.example.convertidorMoneda.modelo.conversion;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface conversionRepo extends ReactiveCrudRepository<conversion, Long> { }
