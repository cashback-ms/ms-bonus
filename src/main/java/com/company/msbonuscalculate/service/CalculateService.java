package com.company.msbonuscalculate.service;

import com.company.common.dto.DepositAndWithdrawRequest;
import com.company.common.dto.DepositAndWithdrawResponse;
import com.company.common.event.TransactionEvent;

import java.math.BigDecimal;

public interface CalculateService {
    void calculate(TransactionEvent event);
    DepositAndWithdrawResponse transfer(DepositAndWithdrawRequest request);
    void payment(Long accountId, BigDecimal amount);
    BigDecimal getBalance(Long accountId);
}
