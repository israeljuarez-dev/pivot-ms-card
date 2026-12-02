package com.proyecto_final.ms_card.application.service;

import com.proyecto_final.ms_card.application.port.in.dto.CardPaymentDto;
import com.proyecto_final.ms_card.application.port.in.use_cases.PayWithCardUseCase;
import com.proyecto_final.ms_card.application.port.out.AccountClientPort;
import com.proyecto_final.ms_card.application.port.out.CardPaymentRepositoryPort;
import com.proyecto_final.ms_card.application.port.out.CardRepositoryPort;
import com.proyecto_final.ms_card.application.validator.CardPaymentValidator;
import com.proyecto_final.ms_card.domain.exception.CardNotFoundException;
import com.proyecto_final.ms_card.domain.model.CardPayment;
import com.proyecto_final.ms_card.domain.model.DebitCard;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class PayWithCardService implements PayWithCardUseCase {

    private final CardRepositoryPort cardRepositoryPort;
    private final CardPaymentRepositoryPort cardPaymentRepositoryPort;
    private final AccountClientPort accountClientPort;
    private final CardPaymentValidator cardPaymentValidator;
    private final Clock clock;

    @Override
    public Single<CardPayment> pay(final CardPaymentDto cardPaymentDto) {
        return cardRepositoryPort.findActiveById(cardPaymentDto.cardId())
                .switchIfEmpty(Single.error(new CardNotFoundException(cardPaymentDto.cardId())))
                .flatMap(card -> {
                    cardPaymentValidator.validate(card, cardPaymentDto.amount());
                    return accountClientPort.debit(card.getAccountId(), cardPaymentDto.amount())
                            .flatMap(account -> cardPaymentRepositoryPort.save(buildPayment(card, cardPaymentDto)));
                });
    }

    private CardPayment buildPayment(final DebitCard card, final CardPaymentDto dto) {
        return CardPayment.builder()
                .cardId(card.getId())
                .amount(dto.amount())
                .merchant(dto.merchant())
                .description(dto.description())
                .occurredAt(Instant.now(clock))
                .build();
    }
}
