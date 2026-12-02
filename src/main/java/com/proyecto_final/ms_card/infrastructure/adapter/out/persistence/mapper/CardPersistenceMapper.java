package com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.mapper;

import com.proyecto_final.ms_card.domain.model.DebitCard;
import com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.entity.CardEntity;
import org.springframework.stereotype.Component;

@Component
public class CardPersistenceMapper {

    public CardEntity toEntity(final DebitCard card) {
        return CardEntity.builder()
                .id(card.getId())
                .cardNumber(card.getCardNumber())
                .accountId(card.getAccountId())
                .customerId(card.getCustomerId())
                .status(card.getStatus())
                .isActive(card.isActive())
                .createdAt(card.getCreatedAt())
                .blockedAt(card.getBlockedAt())
                .canceledAt(card.getCanceledAt())
                .build();
    }

    public DebitCard toDomain(final CardEntity entity) {
        return DebitCard.builder()
                .id(entity.getId())
                .cardNumber(entity.getCardNumber())
                .accountId(entity.getAccountId())
                .customerId(entity.getCustomerId())
                .status(entity.getStatus())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .blockedAt(entity.getBlockedAt())
                .canceledAt(entity.getCanceledAt())
                .build();
    }
}
