package com.tms.streams.assignment3;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Assignment 3: Banking Transaction Analyzer
 * Real-world use case: Banking analytics, Fraud detection, Transaction monitoring
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    private Long transactionId;
    private String accountNumber;
    private TransactionType transactionType;
    private Double amount;
    private LocalDateTime transactionDate;
    private String description;

    public Transaction(String acc001, int i, TransactionType debit, LocalDateTime minusDays, String atm_withdrawal) {
    }

    public enum TransactionType {
        DEBIT, CREDIT, TRANSFER
    }

    /**
     * Check if transaction is suspicious (high amount)
     */
    public boolean isSuspicious() {
        return amount > 100000; // Transactions above 1 lakh
    }

    /**
     * Check if transaction is recent (within last 24 hours)
     */
    public boolean isRecent() {
        return transactionDate.isAfter(LocalDateTime.now().minusDays(1));
    }
}
