package com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.response;

import java.math.BigDecimal;
import java.time.Instant;

public record CardPaymentResponseDto(
        String id,
        String cardId,
        BigDecimal amount,
        String merchant,
        String description,
        Instant occurredAt) {
}
