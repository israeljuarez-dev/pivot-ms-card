package com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.repository;

import com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.entity.CardPaymentEntity;
import io.reactivex.rxjava3.core.Flowable;
import org.springframework.data.repository.reactive.RxJava3CrudRepository;

public interface CardPaymentRepository extends RxJava3CrudRepository<CardPaymentEntity, String> {

    Flowable<CardPaymentEntity> findAllByCardIdOrderByOccurredAtDesc(String cardId);
}
