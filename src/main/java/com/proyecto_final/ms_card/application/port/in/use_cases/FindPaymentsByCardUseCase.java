package com.proyecto_final.ms_card.application.port.in.use_cases;

import com.proyecto_final.ms_card.domain.model.CardPayment;
import io.reactivex.rxjava3.core.Flowable;

public interface FindPaymentsByCardUseCase {

    Flowable<CardPayment> findAllByCard(String cardId);
}
