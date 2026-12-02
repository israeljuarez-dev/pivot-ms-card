package com.proyecto_final.ms_card.domain.exception;

import com.proyecto_final.ms_card.domain.model.CardStatusEnum;

public class CardNotActiveException extends RuntimeException {

    public CardNotActiveException(final String cardId, final CardStatusEnum status) {
        super("Card " + cardId + " is not active for payments, current status: " + status);
    }
}
