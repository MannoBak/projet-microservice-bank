package com.example.tp2_banque.mappers;

import com.example.tp2_banque.dtos.*;
import com.example.tp2_banque.entities.*;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class BankMapper {
    public CustomerDTO fromCustomer(Customer c) {
        return new CustomerDTO(c.getId(), c.getName(), c.getEmail());
    }

    public Customer toCustomer(CustomerDTO dto) {
        Customer c = new Customer();
        c.setId(dto.id());
        c.setName(dto.name());
        c.setEmail(dto.email());
        return c;
    }

    public BankAccountDTO fromBankAccount(BankAccount account) {
        boolean isCurrent = account instanceof CurrentAccount;
        BigDecimal overDraft = isCurrent ? ((CurrentAccount) account).getOverDraft() : null;
        Double rate = !isCurrent && account instanceof SavingAccount ? ((SavingAccount) account).getInterestRate() : null;
        return new BankAccountDTO(
                account.getId(),
                isCurrent ? "CURRENT" : "SAVING",
                account.getCreatedAt(),
                account.getBalance(),
                account.getStatus(),
                account.getCurrency(),
                account.getCustomer().getId(),
                overDraft,
                rate
        );
    }

    public OperationDTO fromOperation(Operation op) {
        return new OperationDTO(
                op.getId(),
                op.getOperationDate(),
                op.getAmount(),
                op.getType(),
                op.getDescription(),
                op.getBankAccount().getId()
        );
    }
}
