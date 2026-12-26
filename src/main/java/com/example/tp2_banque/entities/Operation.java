package com.example.tp2_banque.entities;

import com.example.tp2_banque.enums.OperationType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity
public class Operation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private Date operationDate;
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private OperationType type;

    private String description;

    @ManyToOne(optional = false)
    private BankAccount bankAccount;

    // Getters et setters
    public  Long getId() { return id; }
    public void setId(Long id) {
        this.id = id;
    }

    public Date getOperationDate() {
        return operationDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public OperationType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public void setOperationDate(Date operationDate) {
        this.operationDate = operationDate;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setType(OperationType type) {
        this.type = type;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }
}
