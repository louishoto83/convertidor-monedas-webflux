package com.example.convertidorMoneda.repositorio;

import com.example.convertidorMoneda.modelo.usuario;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface usuarioRepo extends ReactiveCrudRepository<usuario, String> { }