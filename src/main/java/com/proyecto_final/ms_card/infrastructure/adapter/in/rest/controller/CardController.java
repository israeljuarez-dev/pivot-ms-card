package com.proyecto_final.ms_card.infrastructure.adapter.in.rest.controller;

import com.proyecto_final.ms_card.application.port.in.dto.CardCreditDto;
import com.proyecto_final.ms_card.application.port.in.dto.CardPaymentDto;
import com.proyecto_final.ms_card.application.port.in.dto.CreateCardDto;
import com.proyecto_final.ms_card.application.port.in.use_cases.*;
import com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.request.CardPaymentRequestDto;
import com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.request.CreateCardRequestDto;
import com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.response.CardPaymentResponseDto;
import com.proyecto_final.ms_card.infrastructure.adapter.in.rest.dto.response.CardResponseDto;
import com.proyecto_final.ms_card.infrastructure.adapter.in.rest.mapper.CardRestMapper;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cards")
@RequiredArgsConstructor
public class CardController {

    private final CreateCardUseCase createCardUseCase;
    private final FindCardByIdUseCase findCardByIdUseCase;
    private final FindAllCardsByCustomerUseCase findAllCardsByCustomerUseCase;
    private final BlockCardUseCase blockCardUseCase;
    private final DeleteCardUseCase deleteCardUseCase;
    private final PayWithCardUseCase payWithCardUseCase;
    private final FindPaymentsByCardUseCase findPaymentsByCardUseCase;
    private final CreditCardUseCase creditCardUseCase;
    private final CardRestMapper cardRestMapper;

    @PostMapping
    public Single<ResponseEntity<CardResponseDto>> create(@Valid @RequestBody final CreateCardRequestDto request) {
        return createCardUseCase.create(new CreateCardDto(request.accountId(), request.customerId()))
                .map(card -> ResponseEntity.status(HttpStatus.CREATED).body(cardRestMapper.toResponse(card)));
    }

    @GetMapping("/{cardId}")
    public Single<CardResponseDto> findById(@PathVariable final String cardId) {
        return findCardByIdUseCase.findById(cardId).map(cardRestMapper::toResponse);
    }

    @GetMapping
    public Flowable<CardResponseDto> findAllByCustomer(@RequestParam final String customerId) {
        return findAllCardsByCustomerUseCase.findAllByCustomer(customerId).map(cardRestMapper::toResponse);
    }

    @PatchMapping("/{cardId}/block")
    public Single<CardResponseDto> block(@PathVariable final String cardId) {
        return blockCardUseCase.block(cardId).map(cardRestMapper::toResponse);
    }

    @DeleteMapping("/{cardId}")
    public Single<ResponseEntity<Void>> delete(@PathVariable final String cardId) {
        return deleteCardUseCase.delete(cardId)
                .toSingleDefault(ResponseEntity.noContent().<Void>build());
    }

    @PostMapping("/{cardId}/payments")
    public Single<ResponseEntity<CardPaymentResponseDto>> pay(
            @PathVariable final String cardId,
            @Valid @RequestBody final CardPaymentRequestDto request) {
        return payWithCardUseCase.pay(new CardPaymentDto(cardId, request.amount(), request.merchant(), request.description()))
                .map(payment -> ResponseEntity.status(HttpStatus.CREATED).body(cardRestMapper.toResponse(payment)));
    }

    @GetMapping("/{cardId}/payments")
    public Flowable<CardPaymentResponseDto> findPayments(@PathVariable final String cardId) {
        return findPaymentsByCardUseCase.findAllByCard(cardId).map(cardRestMapper::toResponse);
    }

    @PostMapping("/{cardId}/credits")
    public Single<ResponseEntity<CardPaymentResponseDto>> credit(
            @PathVariable final String cardId,
            @Valid @RequestBody final CardPaymentRequestDto request) {
        return creditCardUseCase.credit(new CardCreditDto(cardId, request.amount(), request.merchant(), request.description()))
                .map(payment -> ResponseEntity.status(HttpStatus.CREATED).body(cardRestMapper.toResponse(payment)));
    }
}
