package com.company.msbonuscalculate.service.impl;

import com.company.common.dto.DepositAndWithdrawRequest;
import com.company.common.dto.DepositAndWithdrawResponse;
import com.company.common.event.TransactionEvent;
import com.company.common.exception.InsufficientBalanceException;
import com.company.common.exception.NotFoundException;
import com.company.msbonuscalculate.client.PaymentClient;
import com.company.msbonuscalculate.dao.entity.CashbackEntity;
import com.company.msbonuscalculate.dao.entity.CashbackHistoryEntity;
import com.company.msbonuscalculate.dao.repository.CashbackHistoryRepository;
import com.company.msbonuscalculate.dao.repository.CashbackRepository;
import com.company.msbonuscalculate.service.CalculateService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

import static com.company.msbonuscalculate.mapper.CashbackHistoryMapper.CASHBACK_HISTORY_MAPPER;
import static java.math.BigDecimal.*;
import static java.math.BigDecimal.valueOf;
import static java.math.RoundingMode.HALF_UP;
import static lombok.AccessLevel.PRIVATE;

@Service
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(makeFinal = true, level = PRIVATE)
public class CalculateServiceImpl implements CalculateService {
    CashbackHistoryRepository cashbackHistoryRepository;
    CashbackRepository cashbackRepository;
    PaymentClient paymentClient;

    @Override
    public void calculate(TransactionEvent event) {
        log.info("CalculateServiceImpl.calculate.start event={}", event);
        CashbackEntity cashbackEntity = cashbackRepository.findByPaymentType(event.getPaymentType())
                .orElseThrow(() -> new NotFoundException("Payment type not found"));
        BigDecimal cashback = event.getAmount()
                .multiply(cashbackEntity.getPercent())
                .divide(valueOf(100), 2, HALF_UP);
        BigDecimal currentBalance = cashbackHistoryRepository
                .findTopByAccountIdOrderByIdDesc(event.getAccountId())
                .map(CashbackHistoryEntity::getBalance)
                .orElse(ZERO);
        BigDecimal newBalance = currentBalance.add(cashback);
        CashbackHistoryEntity entity = CASHBACK_HISTORY_MAPPER.eventToEntity(event, cashback, newBalance);
        cashbackHistoryRepository.save(entity);
        log.info("CalculateServiceImpl.calculate.end event={}", event);

    }

    @Override
    public DepositAndWithdrawResponse transfer(DepositAndWithdrawRequest request) {
        log.info("CalculateServiceImpl.transfer.start request={}", request);

        CashbackHistoryEntity cashbackHistoryEntity = getCashbackHistoryEntity(request.getAccountId());
        BigDecimal currentBalance = cashbackHistoryEntity.getBalance();

        if (currentBalance.compareTo(request.getAmount()) < 0) {
            log.warn("Insufficient balance: currentBalance={}, requested={}", currentBalance, request.getAmount());
            throw new InsufficientBalanceException("Insufficient cashback balance");
        }
        cashbackHistoryEntity.setBalance(currentBalance.subtract(request.getAmount()));
        cashbackHistoryRepository.save(cashbackHistoryEntity);
        log.info("CalculateServiceImpl.transfer.end request={}", request);
        return paymentClient.deposit(request);
    }

    @Override
    public void payment(Long accountId, BigDecimal amount) {
        log.info("CalculateServiceImpl.payment.start: accountId={}, amount={}", accountId, amount);
        CashbackHistoryEntity cashbackHistoryEntity = getCashbackHistoryEntity(accountId);
        BigDecimal currentBalance = cashbackHistoryEntity.getBalance();
        if (currentBalance.compareTo(amount) < 0) {
            log.warn("Insufficient balance: currentBalance={}, requested={}", currentBalance, amount);
            throw new InsufficientBalanceException("Insufficient cashback balance");
        }
        BigDecimal newBalance = currentBalance.subtract(amount);
        cashbackHistoryEntity.setBalance(newBalance);
        cashbackHistoryRepository.save(cashbackHistoryEntity);
        log.info("CalculateServiceImpl.payment.start: accountId={}, amount={}", accountId, amount);

    }

    @Override
    public BigDecimal getBalance(Long accountId) {
        log.info("CalculateServiceImpl.getBalance.start: accountId={}", accountId);
        BigDecimal balance = getCashbackHistoryEntity(accountId).getBalance();
        log.info("CalculateServiceImpl.getBalance.start: accountId={}, balance={}", accountId, balance);
        return balance;
    }

    private CashbackHistoryEntity getCashbackHistoryEntity(Long accountId) {
        return cashbackHistoryRepository.findTopByAccountIdOrderByIdDesc(accountId)
                .orElseThrow(() -> {
                    log.error("Cashback history not found for accountId={}", accountId);
                    return new NotFoundException("Cashback history not found");
                });
    }
}
