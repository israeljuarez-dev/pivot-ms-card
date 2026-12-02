package com.proyecto_final.ms_card.application.port.in.use_cases;

import com.proyecto_final.ms_card.application.port.in.dto.CardPaymentDto;
import com.proyecto_final.ms_card.domain.model.CardPayment;
import io.reactivex.rxjava3.core.Single;

public interface PayWithCardUseCase {

    Single<CardPayment> pay(CardPaymentDto cardPaymentDto);
}
