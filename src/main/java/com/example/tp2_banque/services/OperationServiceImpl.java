package com.example.tp2_banque.services;

import com.example.tp2_banque.dtos.OperationDTO;
import com.example.tp2_banque.entities.*;
import com.example.tp2_banque.enums.AccountStatus;
import com.example.tp2_banque.enums.OperationType;
import com.example.tp2_banque.mappers.BankMapper;
import com.example.tp2_banque.exceptions.*;
import com.example.tp2_banque.repositories.BankAccountRepository;
import com.example.tp2_banque.repositories.OperationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Date;

@Service
@Transactional
public class OperationServiceImpl implements OperationService {
    private final BankAccountRepository accountRepository;
    private final OperationRepository operationRepository;
    private final BankMapper mapper;

    public OperationServiceImpl(
            BankAccountRepository accountRepository,
            OperationRepository operationRepository,
            BankMapper mapper) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
        this.mapper = mapper;
    }

    @Override
    public OperationDTO credit(String accountId, BigDecimal amount, String description) {
        validateAmount(amount);
        BankAccount account = findActiveAccount(accountId);
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);

        Operation op = buildOperation(account, amount, OperationType.CREDIT, description);
        return mapper.fromOperation(operationRepository.save(op));
    }

    @Override
    public OperationDTO debit(String accountId, BigDecimal amount, String description) {
        validateAmount(amount);
        BankAccount account = findActiveAccount(accountId);
        BigDecimal allowedFloor = (account instanceof CurrentAccount ca)
                ? ca.getOverDraft().negate()
                : BigDecimal.ZERO;

        BigDecimal projected = account.getBalance().subtract(amount);
        if (projected.compareTo(allowedFloor) < 0) {
            throw new BusinessRuleException("Solde insuffisant / découvert dépassé.");
        }

        account.setBalance(projected);
        accountRepository.save(account);

        Operation op = buildOperation(account, amount, OperationType.DEBIT, description);
        return mapper.fromOperation(operationRepository.save(op));
    }

    @Override
    public void transfer(String sourceAccountId, String destinationAccountId, BigDecimal amount) {
        if (sourceAccountId.equals(destinationAccountId)) {
            throw new BusinessRuleException("Le compte source et le compte cible doivent être différents.");
        }
        BankAccount source = findActiveAccount(sourceAccountId);
        BankAccount dest = findActiveAccount(destinationAccountId);
        if (source.getCurrency() != dest.getCurrency()) {
            throw new BusinessRuleException("Virement inter-devises non supporté sans conversion.");
        }

        debit(sourceAccountId, amount, "Virement vers " + destinationAccountId);
        credit(destinationAccountId, amount, "Virement depuis " + sourceAccountId);
    }

    @Override
    public List<OperationDTO> history(String accountId) {
        return operationRepository.findByBankAccountIdOrderByOperationDateDesc(accountId)
                .stream()
                .map(mapper::fromOperation)
                .toList();
    }

    private BankAccount findActiveAccount(String id) {
        BankAccount account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Compte introuvable : " + id));
        if (account.getStatus() != AccountStatus.ACTIVATED) {
            throw new BusinessRuleException("Opération interdite : compte " + account.getStatus());
        }
        return account;
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessRuleException("Le montant doit être strictement positif.");
        }
    }

    private Operation buildOperation(BankAccount account, BigDecimal amount, OperationType type, String description) {
        Operation op = new Operation();
        op.setOperationDate(new Date());
        op.setAmount(amount);
        op.setType(type);
        op.setDescription(description);
        op.setBankAccount(account);
        return op;
    }
}
