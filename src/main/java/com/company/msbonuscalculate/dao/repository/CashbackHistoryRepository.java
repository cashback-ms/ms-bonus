package com.company.msbonuscalculate.dao.repository;

import com.company.msbonuscalculate.dao.entity.CashbackHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CashbackHistoryRepository extends JpaRepository<CashbackHistoryEntity, Long> {
    Optional<CashbackHistoryEntity> findTopByAccountIdOrderByIdDesc(Long accountId);

}
