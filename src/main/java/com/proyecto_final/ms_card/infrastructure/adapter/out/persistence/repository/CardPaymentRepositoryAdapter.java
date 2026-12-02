package com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.repository;

import com.proyecto_final.ms_card.application.port.out.CardPaymentRepositoryPort;
import com.proyecto_final.ms_card.domain.model.CardPayment;
import com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.mapper.CardPaymentPersistenceMapper;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CardPaymentRepositoryAdapter implements CardPaymentRepositoryPort {

    private final CardPaymentRepository cardPaymentRepository;
    private final CardPaymentPersistenceMapper cardPaymentPersistenceMapper;

    @Override
    public Single<CardPayment> save(final CardPayment cardPayment) {
        return cardPaymentRepository.save(cardPaymentPersistenceMapper.toEntity(cardPayment))
                .map(cardPaymentPersistenceMapper::toDomain);
    }

    @Override
    public Flowable<CardPayment> findAllByCardId(final String cardId) {
        return cardPaymentRepository.findAllByCardIdOrderByOccurredAtDesc(cardId)
                .map(cardPaymentPersistenceMapper::toDomain);
    }
}
