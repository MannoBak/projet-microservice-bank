package com.example.tp2_banque.repositories;

import com.example.tp2_banque.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
