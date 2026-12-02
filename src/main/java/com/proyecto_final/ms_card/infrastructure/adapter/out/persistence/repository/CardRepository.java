package com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.repository;

import com.proyecto_final.ms_card.infrastructure.adapter.out.persistence.entity.CardEntity;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import org.springframework.data.repository.reactive.RxJava3CrudRepository;

public interface CardRepository extends RxJava3CrudRepository<CardEntity, String> {

    Maybe<CardEntity> findByIdAndIsActiveTrue(String id);

    Flowable<CardEntity> findAllByCustomerIdAndIsActiveTrue(String customerId);

    Single<Boolean> existsByCardNumber(String cardNumber);
}
