package com.proyecto_final.ms_card.application.port.out;

import com.proyecto_final.ms_card.domain.model.DebitCard;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;

public interface CardRepositoryPort {

    Single<DebitCard> save(DebitCard card);

    Maybe<DebitCard> findActiveById(String cardId);

    Flowable<DebitCard> findAllActiveByCustomerId(String customerId);

    Single<Boolean> existsByCardNumber(String cardNumber);
}
