package com.proyecto_final.ms_card.application.service;

import com.proyecto_final.ms_card.application.port.in.dto.CardCreditDto;
import com.proyecto_final.ms_card.application.port.in.use_cases.CreditCardUseCase;
import com.proyecto_final.ms_card.application.port.out.AccountClientPort;
import com.proyecto_final.ms_card.application.port.out.CardPaymentRepositoryPort;
import com.proyecto_final.ms_card.application.port.out.CardRepositoryPort;
import com.proyecto_final.ms_card.domain.exception.CardNotFoundException;
import com.proyecto_final.ms_card.domain.model.CardPayment;
import com.proyecto_final.ms_card.domain.model.DebitCard;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class CreditCardService implements CreditCardUseCase {

    private final CardRepositoryPort cardRepositoryPort;
    private final CardPaymentRepositoryPort cardPaymentRepositoryPort;
    private final AccountClientPort accountClientPort;
    private final Clock clock;

    @Override
    public Single<CardPayment> credit(final CardCreditDto dto) {
        return cardRepositoryPort.findActiveById(dto.cardId())
                .switchIfEmpty(Single.error(new CardNotFoundException(dto.cardId())))
                .flatMap(card -> accountClientPort.credit(card.getAccountId(), dto.amount())
                        .flatMap(account -> cardPaymentRepositoryPort.save(buildCredit(card, dto))));
    }

    private CardPayment buildCredit(final DebitCard card, final CardCreditDto dto) {
        return CardPayment.builder()
                .cardId(card.getId())
                .amount(dto.amount())
                .merchant(dto.merchant())
                .description(dto.description())
                .occurredAt(Instant.now(clock))
                .build();
    }
}
