package com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.response;

import com.proyecto_final.ms_card.domain.model.CardStatusEnum;

import java.time.Instant;

public record CardResponseDto(
        String id,
        String maskedCardNumber,
        String accountId,
        String customerId,
        CardStatusEnum status,
        Instant createdAt) {
}
