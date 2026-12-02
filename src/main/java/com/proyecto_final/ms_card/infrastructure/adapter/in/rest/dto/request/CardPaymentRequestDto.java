package com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.request;

import com.proyecto_final.ms_card.infrastructure.adapter.in.rest.validation.CardValidationConstants;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CardPaymentRequestDto(
        @NotNull(message = "amount must not be null")
        @DecimalMin(value = "0.01", message = "amount must be greater than zero") BigDecimal amount,
        @NotBlank(message = "merchant must not be blank")
        @Size(max = CardValidationConstants.MERCHANT_MAX_LENGTH) String merchant,
        @Size(max = CardValidationConstants.DESCRIPTION_MAX_LENGTH) String description) {
}
