package com.company.msbonuscalculate.dto.request;

import com.company.common.enums.PaymentType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

import static lombok.AccessLevel.PRIVATE;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = PRIVATE)
public class CashbackRequest {
    @NotNull(message = "Payment type cannot be null")
    PaymentType paymentType;

    @NotNull(message = "Percent cannot be null")
    @DecimalMin(value = "0.0", inclusive = false, message = "Percent must be greater than 0")
    @DecimalMax(value = "100.0", inclusive = false, message = "Percent must be less than 100")
    BigDecimal percent;
}
