package com.example.tp2_banque.services;

import com.example.tp2_banque.dtos.OperationDTO;

import java.math.BigDecimal;
import java.util.List;

public interface OperationService {
    OperationDTO credit(String accountId, BigDecimal amount, String description);
    OperationDTO debit(String accountId, BigDecimal amount, String description);
    void transfer(String sourceAccountId, String destinationAccountId, BigDecimal amount);
    List<OperationDTO> history(String accountId);
}
