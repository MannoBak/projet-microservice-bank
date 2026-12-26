package com.example.tp2_banque.dtos;

import com.example.tp2_banque.enums.OperationType;

import java.math.BigDecimal;
import java.util.Date;

public record OperationDTO (
        Long id,
        Date operationDate,
        BigDecimal amount,
        OperationType type,
        String description,
        String accountId){}
