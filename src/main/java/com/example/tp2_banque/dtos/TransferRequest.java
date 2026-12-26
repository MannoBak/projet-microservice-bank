package com.example.tp2_banque.dtos;

import java.math.BigDecimal;

public record TransferRequest(String sourceAccountId, String destinationAccountId, BigDecimal amount) {}
