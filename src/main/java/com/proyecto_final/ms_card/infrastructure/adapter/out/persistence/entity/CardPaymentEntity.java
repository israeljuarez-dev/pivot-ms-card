package com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
@Document(collection = "card_payments")
public class CardPaymentEntity {

    @Id
    @EqualsAndHashCode.Include
    private String id;

    @Field(name = "card_id")
    private String cardId;

    @Field(name = "amount", targetType = FieldType.DECIMAL128)
    private BigDecimal amount;

    @Field(name = "merchant")
    private String merchant;

    @Field(name = "description")
    private String description;

    @Field(name = "occurred_at")
    private Instant occurredAt;
}