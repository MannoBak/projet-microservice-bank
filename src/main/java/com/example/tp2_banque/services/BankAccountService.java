package com.example.tp2_banque.services;

import com.example.tp2_banque.dtos.BankAccountDTO;
import com.example.tp2_banque.dtos.CreateAccountRequest;
import com.example.tp2_banque.enums.AccountStatus;

import java.util.List;

public interface BankAccountService {
    BankAccountDTO createAccount(CreateAccountRequest request);
    BankAccountDTO getAccount(String id);
    List<BankAccountDTO> listAccounts();
    List<BankAccountDTO> listAccountsByCustomer(Long customerId);
    BankAccountDTO updateStatus(String id, AccountStatus status);
}
