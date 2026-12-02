package com.proyecto_final.ms_card.application.service;

import com.proyecto_final.ms_card.application.port.in.use_cases.DeleteCardUseCase;
import com.proyecto_final.ms_card.application.port.out.CardRepositoryPort;
import com.proyecto_final.ms_card.domain.exception.CardNotFoundException;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class DeleteCardService implements DeleteCardUseCase {

    private final CardRepositoryPort cardRepositoryPort;
    private final Clock clock;

    @Override
    public Completable delete(final String cardId) {
        return cardRepositoryPort.findActiveById(cardId)
                .switchIfEmpty(Single.error(new CardNotFoundException(cardId)))
                .flatMapCompletable(card -> cardRepositoryPort.save(card.cancel(Instant.now(clock))).ignoreElement());
    }
}