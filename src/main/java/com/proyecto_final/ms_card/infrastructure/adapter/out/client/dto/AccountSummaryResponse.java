package com.proyecto_final.ms_card.infrastructure.adapter.out.client.dto;

import java.math.BigDecimal;

public record AccountSummaryResponse(
        String accountId,
        String customerId,
        BigDecimal balance) {
}