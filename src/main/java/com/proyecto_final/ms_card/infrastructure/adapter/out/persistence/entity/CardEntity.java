package com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.entity;

import com.proyecto_final.ms_card.domain.model.CardStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.Instant;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
@Document(collection = "cards")
public class CardEntity {

    @Id
    @EqualsAndHashCode.Include
    private String id;

    @Indexed(unique = true)
    @Field("card_number")
    private String cardNumber;

    @Field("account_id")
    private String accountId;

    @Field("customer_id")
    private String customerId;

    @Field("status")
    private CardStatusEnum status;

    @Field("is_active")
    private boolean isActive;

    @Field("created_at")
    private Instant createdAt;

    @Field("blocked_at")
    private Instant blockedAt;

    @Field("canceled_at")
    private Instant canceledAt;
}
