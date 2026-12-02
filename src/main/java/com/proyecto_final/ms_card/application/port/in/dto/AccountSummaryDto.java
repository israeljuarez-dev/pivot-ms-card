package com.proyecto_final.ms_card.application.port.in.dto;

import java.math.BigDecimal;

public record AccountSummaryDto(
        String accountId,
        String customerId,
        BigDecimal balance) {
}
