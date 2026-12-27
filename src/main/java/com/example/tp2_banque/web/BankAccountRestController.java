package com.example.tp2_banque.web;

import com.example.tp2_banque.dtos.BankAccountDTO;
import com.example.tp2_banque.dtos.CreateAccountRequest;
import com.example.tp2_banque.enums.AccountStatus;
import com.example.tp2_banque.services.BankAccountService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class BankAccountRestController {
    private final BankAccountService service;

    public BankAccountRestController(BankAccountService service) { this.service = service; }

    @GetMapping
    public List<BankAccountDTO> list() { return service.listAccounts(); }

    @GetMapping("/{id}")
    public BankAccountDTO get(@PathVariable String id) { return service.getAccount(id); }

    @GetMapping("/customer/{customerId}")
    public List<BankAccountDTO> byCustomer(@PathVariable Long customerId) {
        return service.listAccountsByCustomer(customerId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BankAccountDTO create(@RequestBody CreateAccountRequest request) {
        return service.createAccount(request);
    }

    @PatchMapping("/{id}/status")
    public BankAccountDTO updateStatus(@PathVariable String id, @RequestParam AccountStatus status) {
        return service.updateStatus(id, status);
    }
}