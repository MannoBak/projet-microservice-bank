package com.example.tp2_banque.repositories;

import com.example.tp2_banque.entities.BankAccount;
import com.example.tp2_banque.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BankAccountRepository extends JpaRepository<Customer, String> {
    List<BankAccount> findByCustomerId(Long customerId);
}
