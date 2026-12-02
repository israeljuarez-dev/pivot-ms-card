package com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.mapper;

import com.proyecto_final.ms_card.domain.model.CardPayment;
import com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.entity.CardPaymentEntity;
import org.springframework.stereotype.Component;

@Component
public class CardPaymentPersistenceMapper {

    public CardPaymentEntity toEntity(final CardPayment payment) {
        return CardPaymentEntity.builder()
                .id(payment.getId())
                .cardId(payment.getCardId())
                .amount(payment.getAmount())
                .merchant(payment.getMerchant())
                .description(payment.getDescription())
                .occurredAt(payment.getOccurredAt())
                .build();
    }

    public CardPayment toDomain(final CardPaymentEntity entity) {
        return CardPayment.builder()
                .id(entity.getId())
                .cardId(entity.getCardId())
                .amount(entity.getAmount())
                .merchant(entity.getMerchant())
                .description(entity.getDescription())
                .occurredAt(entity.getOccurredAt())
                .build();
    }
}