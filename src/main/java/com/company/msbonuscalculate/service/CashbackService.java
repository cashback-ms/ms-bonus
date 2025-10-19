package com.company.msbonuscalculate.service;

import com.company.msbonuscalculate.dto.request.CashbackRequest;
import com.company.msbonuscalculate.dto.response.CashbackResponse;

public interface CashbackService {
    CashbackResponse save(CashbackRequest request);
}
