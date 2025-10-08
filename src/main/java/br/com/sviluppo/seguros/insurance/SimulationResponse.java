package br.com.sviluppo.seguros.insurance;

import java.math.BigDecimal;

public record SimulationResponse(String clientCPF, InsuranceCategory category, BigDecimal value) {
}
