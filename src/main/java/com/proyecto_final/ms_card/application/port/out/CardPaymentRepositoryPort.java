package com.proyecto_final.ms_card.application.port.out;

import com.proyecto_final.ms_card.domain.model.CardPayment;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;

public interface CardPaymentRepositoryPort {

    Single<CardPayment> save(CardPayment cardPayment);

    Flowable<CardPayment> findAllByCardId(String cardId);
}
