package com.example.tp2_banque.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.math.BigDecimal;

@Entity
@DiscriminatorValue("CA")
public class CurrentAccount extends BankAccount {
    private BigDecimal overDraft = BigDecimal.ZERO;

    public BigDecimal getOverDraft() { return overDraft; }
    public void setOverDraft(BigDecimal overDraft) { this.overDraft = overDraft; }
}
