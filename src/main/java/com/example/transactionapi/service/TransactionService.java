package com.example.transactionapi.service;

import com.example.transactionapi.model.Transaction;
import com.example.transactionapi.model.TransactionStatus;
import com.example.transactionapi.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Transaction> search(TransactionStatus status, String idPrefix) {
        return transactionRepository.findAll().stream()
                .filter(transaction -> transaction.status() == status)
                .filter(transaction -> transaction.transactionId().startsWith(idPrefix))
                .toList();
    }

    public Optional<Transaction> findByTransactionId(String transactionId) {
        return transactionRepository.findByTransactionId(transactionId);
    }

    public List<Transaction> findAll() {
        return transactionRepository.findAll();
    }
}
