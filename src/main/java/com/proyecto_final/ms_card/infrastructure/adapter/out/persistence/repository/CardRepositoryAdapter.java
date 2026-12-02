package com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.repository;

import com.proyecto_final.ms_card.application.port.out.CardRepositoryPort;
import com.proyecto_final.ms_card.domain.model.DebitCard;
import com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.mapper.CardPersistenceMapper;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CardRepositoryAdapter implements CardRepositoryPort {

    private final CardRepository cardRepository;
    private final CardPersistenceMapper cardPersistenceMapper;

    @Override
    public Single<DebitCard> save(final DebitCard card) {
        return cardRepository.save(cardPersistenceMapper.toEntity(card))
                .map(cardPersistenceMapper::toDomain);
    }

    @Override
    public Maybe<DebitCard> findActiveById(final String cardId) {
        return cardRepository.findByIdAndIsActiveTrue(cardId)
                .map(cardPersistenceMapper::toDomain);
    }

    @Override
    public Flowable<DebitCard> findAllActiveByCustomerId(final String customerId) {
        return cardRepository.findAllByCustomerIdAndIsActiveTrue(customerId)
                .map(cardPersistenceMapper::toDomain);
    }

    @Override
    public Single<Boolean> existsByCardNumber(final String cardNumber) {
        return cardRepository.existsByCardNumber(cardNumber);
    }
}
