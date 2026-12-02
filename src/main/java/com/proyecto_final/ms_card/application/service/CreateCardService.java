package com.proyecto_final.ms_card.application.service;

import com.proyecto_final.ms_card.application.port.in.dto.AccountSummaryDto;
import com.proyecto_final.ms_card.application.port.in.dto.CreateCardDto;
import com.proyecto_final.ms_card.application.port.in.use_cases.CreateCardUseCase;
import com.proyecto_final.ms_card.application.port.out.AccountClientPort;
import com.proyecto_final.ms_card.application.port.out.CardNumberGeneratorPort;
import com.proyecto_final.ms_card.application.port.out.CardRepositoryPort;
import com.proyecto_final.ms_card.domain.exception.CardNumberGenerationException;
import com.proyecto_final.ms_card.domain.model.CardStatusEnum;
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
public class CreateCardService implements CreateCardUseCase {

    private static final int MAX_GENERATION_ATTEMPTS = 5;

    private final AccountClientPort accountClientPort;
    private final CardRepositoryPort cardRepositoryPort;
    private final CardNumberGeneratorPort cardNumberGeneratorPort;
    private final Clock clock;

    @Override
    public Single<DebitCard> create(final CreateCardDto createCardDto) {
        return accountClientPort.findAccountById(createCardDto.accountId())
                .flatMap(account -> generateUniqueCardNumber(MAX_GENERATION_ATTEMPTS)
                        .flatMap(cardNumber -> cardRepositoryPort.save(buildCard(createCardDto, account, cardNumber))));
    }

    private Single<String> generateUniqueCardNumber(final int attemptsLeft) {
        if (attemptsLeft <= 0) {
            log.error("No se pudo generar un número de tarjeta único tras varios intentos");
            return Single.error(new CardNumberGenerationException());
        }
        final String candidate = cardNumberGeneratorPort.generate();
        return cardRepositoryPort.existsByCardNumber(candidate)
                .flatMap(exists -> exists
                        ? generateUniqueCardNumber(attemptsLeft - 1)
                        : Single.just(candidate));
    }

    private DebitCard buildCard(final CreateCardDto dto, final AccountSummaryDto account, final String cardNumber) {
        return DebitCard.builder()
                .cardNumber(cardNumber)
                .accountId(account.accountId())
                .customerId(dto.customerId())
                .status(CardStatusEnum.ACTIVE)
                .isActive(true)
                .createdAt(Instant.now(clock))
                .build();
    }
}
