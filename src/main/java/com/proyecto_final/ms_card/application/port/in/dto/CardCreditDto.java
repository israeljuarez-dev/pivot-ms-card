package com.proyecto_final.ms_card.application.port.in.dto;

import java.math.BigDecimal;

public record CardCreditDto(
        String cardId,
        BigDecimal amount,
        String merchant,
        String description) {
}
