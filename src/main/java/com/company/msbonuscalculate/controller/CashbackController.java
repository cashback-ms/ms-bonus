package com.company.msbonuscalculate.controller;

import com.company.msbonuscalculate.dto.request.CashbackRequest;
import com.company.msbonuscalculate.dto.response.CashbackResponse;
import com.company.msbonuscalculate.service.CashbackService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("v1/cashback")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = PRIVATE)
public class CashbackController {
    CashbackService cashbackService;

    @PostMapping("/save")
    @ResponseStatus(CREATED)
    public CashbackResponse save(@RequestBody CashbackRequest request) {
        return cashbackService.save(request);
    }
}
