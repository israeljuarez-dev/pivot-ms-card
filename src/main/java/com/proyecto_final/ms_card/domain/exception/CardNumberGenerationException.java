package com.proyecto_final.ms_card.domain.exception;

public class CardNumberGenerationException extends RuntimeException {

    public CardNumberGenerationException() {
        super("Could not generate a unique card number after several attempts");
    }
}
