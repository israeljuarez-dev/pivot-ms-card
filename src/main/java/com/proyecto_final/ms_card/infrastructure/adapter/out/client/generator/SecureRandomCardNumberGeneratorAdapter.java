package com.proyecto_final.ms_card.infrastructure.adapter.out.client.generator;

import com.proyecto_final.ms_card.application.port.out.CardNumberGeneratorPort;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class SecureRandomCardNumberGeneratorAdapter implements CardNumberGeneratorPort {

    private static final int CARD_NUMBER_LENGTH = 16;
    private static final String DIGITS = "0123456789";

    private final SecureRandom secureRandom = new SecureRandom();

    @Override
    public String generate() {
        final StringBuilder builder = new StringBuilder(CARD_NUMBER_LENGTH);
        for (int i = 0; i < CARD_NUMBER_LENGTH; i++) {
            builder.append(DIGITS.charAt(secureRandom.nextInt(DIGITS.length())));
        }
        return builder.toString();
    }
}