package com.example.tp2_banque.web;

import com.example.tp2_banque.dtos.CustomerDTO;
import com.example.tp2_banque.services.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {
    private final CustomerService service;

    public CustomerRestController(CustomerService service) { this.service = service; }

    @GetMapping
    public List<CustomerDTO> list() { return service.listCustomers(); }

    @GetMapping("/{id}")
    public CustomerDTO get(@PathVariable Long id) { return service.getCustomer(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerDTO create(@RequestBody CustomerDTO dto) { return service.createCustomer(dto); }

    @PutMapping("/{id}")
    public CustomerDTO update(@PathVariable Long id, @RequestBody CustomerDTO dto) {
        return service.updateCustomer(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteCustomer(id); }
}