package com.company.msbonuscalculate.mapper;

import com.company.msbonuscalculate.dao.entity.CashbackEntity;
import com.company.msbonuscalculate.dto.request.CashbackRequest;
import com.company.msbonuscalculate.dto.response.CashbackResponse;

public enum CashbackMapper {
    CASHBACK_MAPPER;
    public CashbackEntity requestToEntity(CashbackRequest request){
        return  CashbackEntity.builder()
                .paymentType(request.getPaymentType())
                .percent(request.getPercent())
                .build();
    }
    public CashbackResponse entityToResponse(CashbackEntity entity){
        return  CashbackResponse.builder()
                .id(entity.getId())
                .percent(entity.getPercent())
                .createAt(entity.getCreateAt())
                .paymentType(entity.getPaymentType())
                .build();
    }
}
