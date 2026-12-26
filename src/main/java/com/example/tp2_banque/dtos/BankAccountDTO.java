package com.example.tp2_banque.dtos;

import com.example.tp2_banque.enums.AccountStatus;
import com.example.tp2_banque.enums.CurrencyType;

import java.math.BigDecimal;
import java.util.Date;

public record BankAccountDTO(
        String id,
        String type,
        Date createdAt,
        BigDecimal balance,
        AccountStatus status,
        CurrencyType currency,
        Long customerId,
        BigDecimal overDraft,
        Double interestRate
) {}
