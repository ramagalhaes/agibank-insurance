package br.com.sviluppo.seguros.insurance;

import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;

@RequiredArgsConstructor
public enum InsuranceCategory {
    BRONZE(new BigDecimal("0.85")),
    SILVER(new BigDecimal("1.00")),
    GOLD(new BigDecimal("1.25"));

    private final BigDecimal factor;

    public BigDecimal priceFor(BigDecimal base) {
        return base.multiply(factor).setScale(2, RoundingMode.HALF_UP);    }
}
