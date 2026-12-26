package com.example.tp2_banque.services;

import com.example.tp2_banque.dtos.BankAccountDTO;
import com.example.tp2_banque.dtos.CreateAccountRequest;
import com.example.tp2_banque.entities.*;
import com.example.tp2_banque.enums.AccountStatus;
import com.example.tp2_banque.exceptions.BusinessRuleException;
import com.example.tp2_banque.exceptions.ResourceNotFoundException;
import com.example.tp2_banque.mappers.BankMapper;
import com.example.tp2_banque.repositories.BankAccountRepository;
import com.example.tp2_banque.repositories.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.UUID;


@Service
@Transactional
public class BankAccountServiceImpl implements BankAccountService {
    private final BankAccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final BankMapper mapper;

    public BankAccountServiceImpl(
            BankAccountRepository accountRepository,
            CustomerRepository customerRepository,
            BankMapper mapper) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.mapper = mapper;
    }

    @Override
    public BankAccountDTO createAccount(CreateAccountRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + request.customerId()));

        if (request.initialBalance() == null || request.initialBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessRuleException("Le solde initial doit être positif ou nul.");
        }

        BankAccount account;
        if ("CURRENT".equalsIgnoreCase(request.type())) {
            CurrentAccount ca = new CurrentAccount();
            ca.setOverDraft(request.overDraft() != null ? request.overDraft() : BigDecimal.ZERO);
            account = ca;
        } else if ("SAVING".equalsIgnoreCase(request.type())) {
            SavingAccount sa = new SavingAccount();
            sa.setInterestRate(request.interestRate() != null ? request.interestRate() : 0.0);
            account = sa;
        } else {
            throw new BusinessRuleException("Type de compte invalide : " + request.type());
        }

        account.setId(UUID.randomUUID().toString());
        account.setCreatedAt(new Date());
        account.setBalance(request.initialBalance());
        account.setCurrency(request.currency());
        account.setStatus(AccountStatus.ACTIVATED);
        account.setCustomer(customer);

        return mapper.fromBankAccount(accountRepository.save(account));
    }

    @Override
    public BankAccountDTO getAccount(String id) {
        BankAccount acc = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Compte introuvable : " + id));
        return mapper.fromBankAccount(acc);
    }

    @Override
    public List<BankAccountDTO> listAccounts() {
        return accountRepository.findAll().stream().map(mapper::fromBankAccount).toList();
    }

    @Override
    public List<BankAccountDTO> listAccountsByCustomer(Long customerId) {
        return accountRepository.findByCustomerId(customerId).stream().map(mapper::fromBankAccount).toList();
    }

    @Override
    public BankAccountDTO updateStatus(String id, AccountStatus status) {
        BankAccount acc = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Compte introuvable : " + id));
        acc.setStatus(status);
        return mapper.fromBankAccount(accountRepository.save(acc));
    }
}
