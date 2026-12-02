package com.proyecto_final.ms_card.application.service;

import com.proyecto_final.ms_card.application.port.in.use_cases.BlockCardUseCase;
import com.proyecto_final.ms_card.application.port.out.CardRepositoryPort;
import com.proyecto_final.ms_card.domain.exception.CardAlreadyBlockedException;
import com.proyecto_final.ms_card.domain.exception.CardNotFoundException;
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
public class BlockCardService implements BlockCardUseCase {

    private final CardRepositoryPort cardRepositoryPort;
    private final Clock clock;

    @Override
    public Single<DebitCard> block(final String cardId) {
        return cardRepositoryPort.findActiveById(cardId)
                .switchIfEmpty(Single.error(new CardNotFoundException(cardId)))
                .flatMap(card -> {
                    if (card.getStatus() == CardStatusEnum.BLOCKED) {
                        log.warn("Intento de bloquear una tarjeta ya bloqueada [cardId={}]", cardId);
                        return Single.error(new CardAlreadyBlockedException(cardId));
                    }
                    return cardRepositoryPort.save(card.block(Instant.now(clock)));
                });
    }
}
