package com.example.tp2_banque.services;

import com.example.tp2_banque.dtos.CustomerDTO;
import com.example.tp2_banque.entities.Customer;
import com.example.tp2_banque.exceptions.ResourceNotFoundException;
import com.example.tp2_banque.mappers.BankMapper;
import com.example.tp2_banque.repositories.CustomerRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repository;
    private final BankMapper mapper;

    public CustomerServiceImpl(CustomerRepository repository, BankMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public CustomerDTO createCustomer(CustomerDTO dto) {
        Customer saved = repository.save(mapper.toCustomer(dto));
        return mapper.fromCustomer(saved);
    }

    @Override
    public CustomerDTO getCustomer(Long id) {
        Customer c = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + id));
        return mapper.fromCustomer(c);
    }

    @Override
    public List<CustomerDTO> listCustomers() {
        return repository.findAll().stream().map(mapper::fromCustomer).toList();
    }

    @Override
    public CustomerDTO updateCustomer(Long id, CustomerDTO dto) {
        Customer c = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + id));
        c.setName(dto.name());
        c.setEmail(dto.email());
        return mapper.fromCustomer(repository.save(c));
    }

    @Override
    public void deleteCustomer(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Client introuvable : " + id);
        }
        repository.deleteById(id);
    }
}