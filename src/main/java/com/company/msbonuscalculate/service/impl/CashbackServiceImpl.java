package com.company.msbonuscalculate.service.impl;

import com.company.msbonuscalculate.dao.entity.CashbackEntity;
import com.company.msbonuscalculate.dao.repository.CashbackRepository;
import com.company.msbonuscalculate.dto.request.CashbackRequest;
import com.company.msbonuscalculate.dto.response.CashbackResponse;
import com.company.msbonuscalculate.service.CashbackService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import static com.company.msbonuscalculate.mapper.CashbackMapper.CASHBACK_MAPPER;
import static lombok.AccessLevel.PRIVATE;

@Service
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(makeFinal = true, level = PRIVATE)
public class CashbackServiceImpl implements CashbackService {
    CashbackRepository cashbackRepository;

    @Override
    public CashbackResponse save(CashbackRequest request) {
        log.info("CashbackServiceImpl.save.start request={}", request);
        CashbackEntity cashbackEntity = CASHBACK_MAPPER.requestToEntity(request);
        cashbackRepository.save(cashbackEntity);
        log.info("CashbackServiceImpl.save.end request={}", request);
        return CASHBACK_MAPPER.entityToResponse(cashbackEntity);
    }
}
