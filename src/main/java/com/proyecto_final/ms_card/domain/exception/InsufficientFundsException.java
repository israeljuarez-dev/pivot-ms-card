package com.proyecto_final.ms_card.domain.exception;

public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(final String accountId) {
        super("Account " + accountId + " has insufficient funds for this payment");
    }
}
