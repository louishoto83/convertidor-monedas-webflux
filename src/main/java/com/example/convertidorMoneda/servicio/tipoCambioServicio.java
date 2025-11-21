package com.example.convertidorMoneda.servicio;

import com.example.convertidorMoneda.dto.conversionRequest;
import com.example.convertidorMoneda.dto.tipoCambioDto;
import com.example.convertidorMoneda.modelo.tipoCambio;
import com.example.convertidorMoneda.modelo.conversion;
import com.example.convertidorMoneda.repositorio.tipoCambioRepo;
import com.example.convertidorMoneda.repositorio.conversionRepo;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import java.math.BigDecimal;
import java.time.Instant;

@Service
public class tipoCambioServicio {

    private final tipoCambioRepo rateRepo;
    private final conversionRepo auditRepo;

    public tipoCambioServicio(tipoCambioRepo rateRepo, conversionRepo auditRepo) {
        this.rateRepo = rateRepo;
        this.auditRepo = auditRepo;
    }

    public Mono<BigDecimal> convert(conversionRequest req) {
        return rateRepo.findByFromCurrencyAndToCurrency(req.fromCurrency(), req.toCurrency())
                .switchIfEmpty(Mono.error(new RuntimeException("Tipo de cambio no encontrado")))
                .flatMap(rate -> {
                    BigDecimal converted = req.amount().multiply(rate.getRate());
// obtener usuario desde security context
                    return ReactiveSecurityContextHolder.getContext()
                            .map(ctx -> ctx.getAuthentication().getName())
                            .defaultIfEmpty("anonymous")
                            .flatMap(username -> {
                                conversion aud = new conversion();
                                aud.setUsername(username);
                                aud.setFromCurrency(req.fromCurrency());
                                aud.setToCurrency(req.toCurrency());
                                aud.setOriginalAmount(req.amount());
                                aud.setConvertedAmount(converted);
                                aud.setUsedRate(rate.getRate());
                                aud.setRequestedAt(Instant.now());
                                return auditRepo.save(aud).thenReturn(converted);
                            });
                });
    }

    public Mono<tipoCambioDto> saveRate(tipoCambioDto dto, String username) {

        tipoCambio rate = new tipoCambio();
        rate.setFromCurrency(dto.fromCurrency());
        rate.setToCurrency(dto.toCurrency());
        rate.setRate(dto.rate());

        return rateRepo.save(rate)
                .flatMap(saved -> segServicio
                        .registrar(username, "REGISTRAR_RATE",
                                "Registró tipo de cambio " + saved.getId())
                        .thenReturn(toDto(saved))
                );
    }
}
