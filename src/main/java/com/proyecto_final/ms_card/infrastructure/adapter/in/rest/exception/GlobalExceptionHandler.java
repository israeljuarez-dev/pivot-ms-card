package com.proyecto_final.ms_card.infrastructure.adapter.in.rest.exception;

import com.proyecto_final.ms_card.domain.exception.*;
import com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.response.ErrorResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;

import java.time.Clock;
import java.time.Instant;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private final Clock clock;

    public GlobalExceptionHandler(final Clock clock) {
        this.clock = clock;
    }

    @ExceptionHandler(CardNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleCardNotFound(final CardNotFoundException exception) {
        log.warn(exception.getMessage());
        return build(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleAccountNotFound(final AccountNotFoundException exception) {
        log.warn(exception.getMessage());
        return build(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(CardAlreadyBlockedException.class)
    public ResponseEntity<ErrorResponseDto> handleCardAlreadyBlocked(final CardAlreadyBlockedException exception) {
        log.warn(exception.getMessage());
        return build(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler({CardNotActiveException.class, InsufficientFundsException.class})
    public ResponseEntity<ErrorResponseDto> handleUnprocessable(final RuntimeException exception) {
        log.warn(exception.getMessage());
        return build(HttpStatus.UNPROCESSABLE_CONTENT, exception.getMessage());
    }

    @ExceptionHandler({IllegalArgumentException.class, WebExchangeBindException.class})
    public ResponseEntity<ErrorResponseDto> handleBadRequest(final Exception exception) {
        log.warn(exception.getMessage());
        return build(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    @ExceptionHandler(CardNumberGenerationException.class)
    public ResponseEntity<ErrorResponseDto> handleCardNumberGeneration(final CardNumberGenerationException exception) {
        log.error(exception.getMessage());
        return build(HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleUnexpected(final Exception exception) {
        log.error("Unexpected error", exception);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error occurred");
    }

    private ResponseEntity<ErrorResponseDto> build(final HttpStatus status, final String message) {
        return ResponseEntity.status(status)
                .body(new ErrorResponseDto(status.value(), message, Instant.now(clock)));
    }
}