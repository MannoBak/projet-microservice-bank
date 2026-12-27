package com.example.tp2_banque.web;

import com.example.tp2_banque.dtos.OperationDTO;
import com.example.tp2_banque.dtos.OperationRequest;
import com.example.tp2_banque.dtos.TransferRequest;
import com.example.tp2_banque.services.OperationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/operations")
public class OperationRestController {
    private final OperationService service;

    public OperationRestController(OperationService service) { this.service = service; }

    @GetMapping("/account/{accountId}")
    public List<OperationDTO> history(@PathVariable String accountId) {
        return service.history(accountId);
    }

    @PostMapping("/credit")
    @ResponseStatus(HttpStatus.CREATED)
    public OperationDTO credit(@RequestBody OperationRequest req) {
        return service.credit(req.accountId(), req.amount(), req.description());
    }

    @PostMapping("/debit")
    @ResponseStatus(HttpStatus.CREATED)
    public OperationDTO debit(@RequestBody OperationRequest req) {
        return service.debit(req.accountId(), req.amount(), req.description());
    }

    @PostMapping("/transfer")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void transfer(@RequestBody TransferRequest req) {
        service.transfer(req.sourceAccountId(), req.destinationAccountId(), req.amount());
    }
}