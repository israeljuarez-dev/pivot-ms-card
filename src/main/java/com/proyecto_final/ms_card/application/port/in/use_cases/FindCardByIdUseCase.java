package com.proyecto_final.ms_card.application.port.in.use_cases;

import com.proyecto_final.ms_card.domain.model.DebitCard;
import io.reactivex.rxjava3.core.Single;

public interface FindCardByIdUseCase {

    Single<DebitCard> findById(String cardId);
}