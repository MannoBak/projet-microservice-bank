package com.example.tp2_banque.dtos;

import com.example.tp2_banque.enums.CurrencyType;

import java.math.BigDecimal;

public record CreateAccountRequest(
        String type, // "CURRENT" ou "SAVING"
        Long customerId,
        BigDecimal initialBalance,
        CurrencyType currency,
        BigDecimal overDraft,
        Double interestRate
) {}