package com.proyecto_final.ms_card.application.service;

import com.proyecto_final.ms_card.application.port.in.use_cases.FindPaymentsByCardUseCase;
import com.proyecto_final.ms_card.application.port.out.CardPaymentRepositoryPort;
import com.proyecto_final.ms_card.application.port.out.CardRepositoryPort;
import com.proyecto_final.ms_card.domain.exception.CardNotFoundException;
import com.proyecto_final.ms_card.domain.model.CardPayment;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindPaymentsByCardService implements FindPaymentsByCardUseCase {

    private final CardRepositoryPort cardRepositoryPort;
    private final CardPaymentRepositoryPort cardPaymentRepositoryPort;

    @Override
    public Flowable<CardPayment> findAllByCard(final String cardId) {
        return cardRepositoryPort.findActiveById(cardId)
                .switchIfEmpty(Single.error(new CardNotFoundException(cardId)))
                .flatMapPublisher(card -> cardPaymentRepositoryPort.findAllByCardId(card.getId()));
    }
}
