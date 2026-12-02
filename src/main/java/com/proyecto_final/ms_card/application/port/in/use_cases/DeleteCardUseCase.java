package com.proyecto_final.ms_card.application.port.in.use_cases;

import io.reactivex.rxjava3.core.Completable;

public interface DeleteCardUseCase {

    Completable delete(String cardId);
}
