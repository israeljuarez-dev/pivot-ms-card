package com.proyecto_final.ms_card.application.service;

import com.proyecto_final.ms_card.application.port.in.use_cases.FindAllCardsByCustomerUseCase;
import com.proyecto_final.ms_card.application.port.out.CardRepositoryPort;
import com.proyecto_final.ms_card.domain.model.DebitCard;
import io.reactivex.rxjava3.core.Flowable;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindAllCardsByCustomerService implements FindAllCardsByCustomerUseCase {

    private final CardRepositoryPort cardRepositoryPort;

    @Override
    public Flowable<DebitCard> findAllByCustomer(final String customerId) {
        return cardRepositoryPort.findAllActiveByCustomerId(customerId);
    }
}
