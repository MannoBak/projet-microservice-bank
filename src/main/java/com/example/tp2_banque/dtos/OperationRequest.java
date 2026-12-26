package com.example.tp2_banque.dtos;

import java.math.BigDecimal;

public record OperationRequest(String accountId, BigDecimal amount, String description) {}
