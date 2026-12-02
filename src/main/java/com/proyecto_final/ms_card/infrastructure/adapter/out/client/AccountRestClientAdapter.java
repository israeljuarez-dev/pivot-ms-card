package com.proyecto_final.ms_card.infrastructure.adapter.out.client;

import com.proyecto_final.ms_card.application.port.in.dto.AccountSummaryDto;
import com.proyecto_final.ms_card.application.port.out.AccountClientPort;
import com.proyecto_final.ms_card.domain.exception.AccountNotFoundException;
import com.proyecto_final.ms_card.domain.exception.InsufficientFundsException;
import com.proyecto_final.ms_card.infrastructure.adapter.out.client.dto.AccountSummaryResponse;
import com.proyecto_final.ms_card.infrastructure.adapter.out.client.dto.DebitAccountRequest;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

// Adaptador: traduce errores de infraestructura (HTTP) a excepciones de dominio,
// para que la capa de aplicación nunca conozca WebClient ni códigos HTTP.
@Slf4j
@Component
@RequiredArgsConstructor
public class AccountRestClientAdapter implements AccountClientPort {

    private final WebClient accountWebClient;

    @Override
    public Single<AccountSummaryDto> findAccountById(final String accountId) {
        return Flowable.fromPublisher(
                        accountWebClient.get()
                                .uri("/accounts/{accountId}", accountId)
                                .retrieve()
                                .bodyToMono(AccountSummaryResponse.class))
                .firstOrError()
                .map(this::toDto)
                .onErrorResumeNext(error -> Single.error(translateError(error, accountId)));
    }

    @Override
    public Single<AccountSummaryDto> debit(final String accountId, final BigDecimal amount) {
        return Flowable.fromPublisher(
                        accountWebClient.post()
                                .uri("/accounts/{accountId}/debit", accountId)
                                .bodyValue(new DebitAccountRequest(amount))
                                .retrieve()
                                .bodyToMono(AccountSummaryResponse.class))
                .firstOrError()
                .map(this::toDto)
                .onErrorResumeNext(error -> Single.error(translateError(error, accountId)));
    }

    @Override
    public Single<AccountSummaryDto> credit(final String accountId, final BigDecimal amount) {
        return Flowable.fromPublisher(
                        accountWebClient.post()
                                .uri("/accounts/{accountId}/credit", accountId)
                                .bodyValue(new DebitAccountRequest(amount))
                                .retrieve()
                                .bodyToMono(AccountSummaryResponse.class))
                .firstOrError()
                .map(this::toDto)
                .onErrorResumeNext(error -> Single.error(translateError(error, accountId)));
    }

    private AccountSummaryDto toDto(final AccountSummaryResponse response) {
        return new AccountSummaryDto(response.accountId(), response.customerId(), response.balance());
    }

    private Throwable translateError(final Throwable error, final String accountId) {
        if (error instanceof WebClientResponseException responseException) {
            if (responseException.getStatusCode() == HttpStatus.NOT_FOUND) {
                log.warn("Cuenta no encontrada en ms-account [accountId={}]", accountId);
                return new AccountNotFoundException(accountId);
            }
            if (responseException.getStatusCode() == HttpStatus.CONFLICT
                    || responseException.getStatusCode() == HttpStatus.UNPROCESSABLE_CONTENT) {
                log.warn("Fondos insuficientes en ms-account [accountId={}]", accountId);
                return new InsufficientFundsException(accountId);
            }
        }
        log.error("Error inesperado al comunicarse con ms-account [accountId={}]", accountId, error);
        return error;
    }
}
