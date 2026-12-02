package com.proyecto_final.ms_card.infrastructure.adapter.in.rest.mapper;

import com.proyecto_final.ms_card.domain.model.CardPayment;
import com.proyecto_final.ms_card.domain.model.DebitCard;
import com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.response.CardPaymentResponseDto;
import com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.response.CardResponseDto;
import org.springframework.stereotype.Component;

@Component
public class CardRestMapper {

    private static final int VISIBLE_DIGITS = 4;
    private static final String MASK_PREFIX = "•••• •••• •••• ";

    public CardResponseDto toResponse(final DebitCard card) {
        return new CardResponseDto(
                card.getId(),
                maskCardNumber(card.getCardNumber()),
                card.getAccountId(),
                card.getCustomerId(),
                card.getStatus(),
                card.getCreatedAt());
    }

    public CardPaymentResponseDto toResponse(final CardPayment payment) {
        return new CardPaymentResponseDto(
                payment.getId(),
                payment.getCardId(),
                payment.getAmount(),
                payment.getMerchant(),
                payment.getDescription(),
                payment.getOccurredAt());
    }

    private String maskCardNumber(final String cardNumber) {
        return MASK_PREFIX + cardNumber.substring(cardNumber.length() - VISIBLE_DIGITS);
    }
}