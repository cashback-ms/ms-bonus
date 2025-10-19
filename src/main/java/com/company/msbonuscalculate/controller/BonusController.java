package com.company.msbonuscalculate.controller;

import com.company.common.dto.DepositAndWithdrawRequest;
import com.company.common.dto.DepositAndWithdrawResponse;
import com.company.msbonuscalculate.service.impl.CalculateServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping("v1/bonus")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = PRIVATE)
public class BonusController {
    CalculateServiceImpl calculateService;

    @PostMapping("/transfer")
    @ResponseStatus(OK)
    public DepositAndWithdrawResponse transfer(@RequestBody DepositAndWithdrawRequest request) {
        return calculateService.transfer(request);
    }

    @PostMapping("/payment/{accountId}/{amount}")
    @ResponseStatus(OK)
    public void payment(@PathVariable Long accountId, @PathVariable BigDecimal amount) {
        calculateService.payment(accountId, amount);
    }

    @GetMapping("/balance/{accountId}")
    @ResponseStatus(OK)
    public BigDecimal getBalance(@PathVariable Long accountId) {
        return calculateService.getBalance(accountId);

    }

}
