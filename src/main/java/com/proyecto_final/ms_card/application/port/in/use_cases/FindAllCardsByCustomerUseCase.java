package com.proyecto_final.ms_card.application.port.in.use_cases;

import com.proyecto_final.ms_card.domain.model.DebitCard;
import io.reactivex.rxjava3.core.Flowable;

public interface FindAllCardsByCustomerUseCase {

    Flowable<DebitCard> findAllByCustomer(String customerId);
}
