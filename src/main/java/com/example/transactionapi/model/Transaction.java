package com.example.transactionapi.model;

import java.math.BigDecimal;

public record Transaction(
        String transactionId,
        String referenceId,
        BigDecimal amount,
        TransactionStatus status,
        TransactionType type
) {
}
