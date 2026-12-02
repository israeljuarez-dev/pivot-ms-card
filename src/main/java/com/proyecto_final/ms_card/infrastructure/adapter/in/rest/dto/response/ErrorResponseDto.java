package com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.response;

import java.time.Instant;

public record ErrorResponseDto(
        int status,
        String message,
        Instant timestamp) {
}
