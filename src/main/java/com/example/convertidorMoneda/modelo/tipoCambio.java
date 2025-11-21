package com.example.convertidorMoneda.modelo;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.math.BigDecimal;

@Table("tipoCambio")
public class tipoCambio {
    @Id
    private Long id;
    private String fromCurrency; // e.g. "USD"
    private String toCurrency; // e.g. "PEN"
    private BigDecimal rate; // tipo de cambio

    public tipoCambio() {

    }

    public String getFromCurrency() {
        return fromCurrency;
    }

    public String getToCurrency() {
        return toCurrency;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setFromCurrency(String fromCurrency) {
        this.fromCurrency = fromCurrency;
    }

    public void setToCurrency(String toCurrency) {
        this.toCurrency = toCurrency;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }
}
