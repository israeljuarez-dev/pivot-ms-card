package com.proyecto_final.ms_card.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
public class CardPayment {

    @EqualsAndHashCode.Include
    private String id;
    private String cardId;
    private BigDecimal amount;
    private String merchant;
    private String description;
    private Instant occurredAt;
}