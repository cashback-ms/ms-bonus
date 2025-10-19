package com.company.msbonuscalculate.client;

import com.company.common.dto.DepositAndWithdrawRequest;
import com.company.common.dto.DepositAndWithdrawResponse;
import com.company.msbonuscalculate.config.FeignClientConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(
        name = "ms-payment",
        url = "${payment.service-url}",
        configuration = FeignClientConfig.class
)
public interface PaymentClient {

    @PostMapping("${payment.deposit-path}")
    DepositAndWithdrawResponse deposit(@RequestBody DepositAndWithdrawRequest request);
}