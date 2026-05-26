package com.example.transactionapi.controller;

import com.example.transactionapi.model.Transaction;
import com.example.transactionapi.model.TransactionStatus;
import com.example.transactionapi.service.TransactionService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/search")
    public List<Transaction> search(
            @RequestParam TransactionStatus status,
            @RequestParam @NotBlank(message = "idPrefix is required") String idPrefix
    ) {
        return transactionService.search(status, idPrefix);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<Transaction> getByTransactionId(@PathVariable String transactionId) {
        return transactionService.findByTransactionId(transactionId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Transaction> getAll() {
        return transactionService.findAll();
    }
}
