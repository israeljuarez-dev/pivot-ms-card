package com.proyecto_final.ms_card.domain.exception;

public class CardAlreadyBlockedException extends RuntimeException {

    public CardAlreadyBlockedException(final String cardId) {
        super("Card is already blocked with id: " + cardId);
    }
}
