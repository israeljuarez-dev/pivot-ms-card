package com.proyecto_final.ms_card.application.validator;

import com.proyecto_final.ms_card.domain.exception.CardNotActiveException;
import com.proyecto_final.ms_card.domain.model.DebitCard;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CardPaymentValidator {

    private static final BigDecimal MIN_PAYMENT_AMOUNT = BigDecimal.ZERO;

    public void validate(final DebitCard card, final BigDecimal amount) {
        if (!card.isUsableForPayment()) {
            throw new CardNotActiveException(card.getId(), card.getStatus());
        }
        if (amount == null || amount.compareTo(MIN_PAYMENT_AMOUNT) <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
    }
}