package com.company.msbonuscalculate.dao.repository;

import com.company.common.enums.PaymentType;
import com.company.msbonuscalculate.dao.entity.CashbackEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CashbackRepository extends JpaRepository<CashbackEntity, Long> {
    Optional<CashbackEntity> findByPaymentType(PaymentType paymentType);
}
