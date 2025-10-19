package com.company.msbonuscalculate.mapper;

import com.company.common.event.TransactionEvent;
import com.company.msbonuscalculate.dao.entity.CashbackHistoryEntity;

import java.math.BigDecimal;

public enum CashbackHistoryMapper {
    CASHBACK_HISTORY_MAPPER;

    public CashbackHistoryEntity eventToEntity(TransactionEvent event, BigDecimal cashback, BigDecimal newBalance) {
        return CashbackHistoryEntity.builder()
                .timestamp(event.getTimestamp())
                .accountId(event.getAccountId())
                .cashbackAmount(cashback)
                .paymentType(event.getPaymentType())
                .balance(newBalance)
                .build();
    }
}
