package com.proyecto_final.ms_card.domain.exception;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(final String accountId) {
        super("Account not found with id: " + accountId);
    }
}
