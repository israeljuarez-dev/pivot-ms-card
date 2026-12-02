package com.proyecto_final.ms_card.application.service;

import com.proyecto_final.ms_card.application.port.in.use_cases.FindCardByIdUseCase;
import com.proyecto_final.ms_card.application.port.out.CardRepositoryPort;
import com.proyecto_final.ms_card.domain.exception.CardNotFoundException;
import com.proyecto_final.ms_card.domain.model.DebitCard;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindCardByIdService implements FindCardByIdUseCase {

    private final CardRepositoryPort cardRepositoryPort;

    @Override
    public Single<DebitCard> findById(final String cardId) {
        return cardRepositoryPort.findActiveById(cardId)
                .switchIfEmpty(Single.error(new CardNotFoundException(cardId)));
    }
}