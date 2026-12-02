package com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CreateCardRequestDto(
        @NotBlank(message = "accountId must not be blank") String accountId,
        @NotBlank(message = "customerId must not be blank") String customerId) {
}
