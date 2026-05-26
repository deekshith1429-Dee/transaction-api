package com.example.transactionapi.repository;

import com.example.transactionapi.model.Transaction;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Repository
public class TransactionRepository {

    private final ObjectMapper objectMapper;
    private List<Transaction> transactions = List.of();

    public TransactionRepository(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @PostConstruct
    void loadTransactions() throws IOException {
        ClassPathResource resource = new ClassPathResource("transactions.json");
        try (InputStream inputStream = resource.getInputStream()) {
            List<Transaction> loadedTransactions = objectMapper.readValue(
                    inputStream,
                    new TypeReference<>() {
                    }
            );
            transactions = Collections.unmodifiableList(new ArrayList<>(loadedTransactions));
        }
    }

    public List<Transaction> findAll() {
        return transactions;
    }

    public Optional<Transaction> findByTransactionId(String transactionId) {
        return transactions.stream()
                .filter(transaction -> transaction.transactionId().equals(transactionId))
                .findFirst();
    }
}
