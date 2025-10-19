package com.company.msbonuscalculate.dao.entity;

import com.company.common.enums.PaymentType;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static jakarta.persistence.EnumType.STRING;
import static jakarta.persistence.GenerationType.IDENTITY;
import static lombok.AccessLevel.PRIVATE;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = PRIVATE)
@Entity
@Table(name = "cashback_history")
public class CashbackHistoryEntity {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;
    BigDecimal cashbackAmount;
    BigDecimal balance;
    Long accountId;
    @Enumerated(STRING)
    PaymentType paymentType;
    @CreationTimestamp
    LocalDateTime timestamp;
}
