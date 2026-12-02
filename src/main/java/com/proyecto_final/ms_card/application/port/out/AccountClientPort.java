package com.proyecto_final.ms_card.application.port.out;

import com.proyecto_final.ms_card.application.port.in.dto.AccountSummaryDto;
import io.reactivex.rxjava3.core.Single;

import java.math.BigDecimal;

public interface AccountClientPort {

    Single<AccountSummaryDto> findAccountById(String accountId);

    Single<AccountSummaryDto> debit(String accountId, BigDecimal amount);

    Single<AccountSummaryDto> credit(String accountId, BigDecimal amount);
}
