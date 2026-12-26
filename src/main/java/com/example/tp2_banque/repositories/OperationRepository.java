package com.example.tp2_banque.repositories;

import com.example.tp2_banque.entities.Operation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OperationRepository extends JpaRepository<Operation, Long> {
    List<Operation> findByBankAccountIdOrderByOperationDateDesc(String accountId);
}
