package com.proyecto_final.ms_card.domain.exception;

public class CardNotFoundException extends RuntimeException {

    public CardNotFoundException(final String cardId) {
        super("Card not found with id: " + cardId);
    }
}
