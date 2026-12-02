package com.proyecto_final.ms_card.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class DebitCard {

    @EqualsAndHashCode.Include
    private String id;
    private String cardNumber;
    private String accountId;
    private String customerId;
    private CardStatusEnum status;
    private boolean isActive;
    private Instant createdAt;
    private Instant blockedAt;
    private Instant canceledAt;

    public DebitCard block(final Instant now) {
        this.status = CardStatusEnum.BLOCKED;
        this.blockedAt = now;
        return this;
    }

    public DebitCard cancel(final Instant now) {
        this.status = CardStatusEnum.CANCELLED;
        this.isActive = false;
        this.canceledAt = now;
        return this;
    }

    public boolean isUsableForPayment() {
        return isActive && status == CardStatusEnum.ACTIVE;
    }
}
