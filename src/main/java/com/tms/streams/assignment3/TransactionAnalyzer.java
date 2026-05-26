package com.tms.streams.assignment3;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Banking Transaction Analyzer
 * Demonstrates: Streams, Parallel Streams, Aggregation, Fraud detection
 */
public class TransactionAnalyzer {

    private final List<Transaction> transactions;

    public TransactionAnalyzer(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    /**
     * Task 1: Find all debit transactions
     */
    public List<Transaction> findAllDebitTransactions() {
        return transactions.stream()
                .filter(t -> t.getTransactionType() == Transaction.TransactionType.DEBIT)
                .collect(Collectors.toList());
    }

    /**
     * Task 2: Find transactions above ₹50,000
     */
    public List<Transaction> findHighValueTransactions() {
        return transactions.stream()
                .filter(t -> t.getAmount() > 50000)
                .collect(Collectors.toList());
    }

    /**
     * Task 3: Calculate total credited amount
     */
    public double calculateTotalCreditedAmount() {
        return transactions.stream()
                .filter(t -> t.getTransactionType() == Transaction.TransactionType.CREDIT)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    /**
     * Task 4: Group transactions by type
     */
    public Map<Transaction.TransactionType, List<Transaction>> groupTransactionsByType() {
        return transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getTransactionType));
    }

    /**
     * Task 5: Find latest transaction
     */
    public Optional<Transaction> findLatestTransaction() {
        return transactions.stream()
                .max(Comparator.comparing(Transaction::getTransactionDate));
    }

    /**
     * Task 6: Sort transactions by amount descending
     */
    public List<Transaction> sortTransactionsByAmountDesc() {
        return transactions.stream()
                .sorted(Comparator.comparing(Transaction::getAmount).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Task 7: Use Parallel Stream for processing large datasets
     */
    public double calculateTotalAmountParallel() {
        return transactions.parallelStream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    /**
     * Advanced Challenge 1: Find fraud suspicious transactions
     */
    public List<Transaction> findSuspiciousTransactions() {
        return transactions.stream()
                .filter(Transaction::isSuspicious)
                .collect(Collectors.toList());
    }

    /**
     * Advanced Challenge 2: Find duplicate transaction amounts
     */
    public Map<Double, Long> findDuplicateTransactionAmounts() {
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getAmount,
                        Collectors.counting()
                ))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    /**
     * Advanced Challenge 3: Top 5 highest transactions
     */
    public List<Transaction> getTop5HighestTransactions() {
        return transactions.stream()
                .sorted(Comparator.comparing(Transaction::getAmount).reversed())
                .limit(5)
                .collect(Collectors.toList());
    }

    /**
     * Bonus: Get transaction statistics by type
     */
    public Map<Transaction.TransactionType, TransactionStats> getTransactionStatsByType() {
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getTransactionType,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> {
                                    DoubleSummaryStatistics stats = list.stream()
                                            .mapToDouble(Transaction::getAmount)
                                            .summaryStatistics();
                                    return TransactionStats.builder()
                                            .count(stats.getCount())
                                            .total(stats.getSum())
                                            .average(stats.getAverage())
                                            .min(stats.getMin())
                                            .max(stats.getMax())
                                            .build();
                                }
                        )
                ));
    }

    /**
     * Bonus: Find transactions in date range
     */
    public List<Transaction> findTransactionsInDateRange(LocalDateTime start, LocalDateTime end) {
        return transactions.stream()
                .filter(t -> t.getTransactionDate().isAfter(start) && 
                            t.getTransactionDate().isBefore(end))
                .collect(Collectors.toList());
    }

    /**
     * Bonus: Get account-wise transaction summary
     */
    public Map<String, AccountSummary> getAccountWiseSummary() {
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getAccountNumber,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> {
                                    double totalDebit = list.stream()
                                            .filter(t -> t.getTransactionType() == Transaction.TransactionType.DEBIT)
                                            .mapToDouble(Transaction::getAmount)
                                            .sum();
                                    double totalCredit = list.stream()
                                            .filter(t -> t.getTransactionType() == Transaction.TransactionType.CREDIT)
                                            .mapToDouble(Transaction::getAmount)
                                            .sum();
                                    return AccountSummary.builder()
                                            .accountNumber(list.get(0).getAccountNumber())
                                            .totalTransactions(list.size())
                                            .totalDebit(totalDebit)
                                            .totalCredit(totalCredit)
                                            .balance(totalCredit - totalDebit)
                                            .build();
                                }
                        )
                ));
    }

    /**
     * Bonus: Detect potential fraud patterns
     */
    public List<FraudAlert> detectFraudPatterns() {
        List<FraudAlert> alerts = new ArrayList<>();

        // Pattern 1: Multiple high-value transactions in short time
        Map<String, List<Transaction>> accountTransactions = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getAccountNumber));

        accountTransactions.forEach((account, txns) -> {
            long suspiciousCount = txns.stream()
                    .filter(Transaction::isSuspicious)
                    .filter(Transaction::isRecent)
                    .count();

            if (suspiciousCount >= 3) {
                alerts.add(FraudAlert.builder()
                        .accountNumber(account)
                        .alertType("MULTIPLE_HIGH_VALUE_TRANSACTIONS")
                        .severity("HIGH")
                        .transactionCount(suspiciousCount)
                        .build());
            }
        });

        return alerts;
    }

    @lombok.Data
    @lombok.Builder
    public static class TransactionStats {
        private long count;
        private double total;
        private double average;
        private double min;
        private double max;
    }

    @lombok.Data
    @lombok.Builder
    public static class AccountSummary {
        private String accountNumber;
        private int totalTransactions;
        private double totalDebit;
        private double totalCredit;
        private double balance;
    }

    @lombok.Data
    @lombok.Builder
    public static class FraudAlert {
        private String accountNumber;
        private String alertType;
        private String severity;
        private long transactionCount;
    }


    // ==================== DEMO MAIN METHOD ====================
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("ASSIGNMENT 3: Banking Transaction Analyzer Demo");
        System.out.println("=".repeat(80));
        System.out.println();

        // Create sample transactions
        List<Transaction> transactions = Arrays.asList(
                new Transaction("ACC001", 25000, Transaction.TransactionType.DEBIT, 
                        LocalDateTime.now().minusDays(5), "ATM Withdrawal"),
                new Transaction("ACC002", 75000, Transaction.TransactionType.CREDIT, 
                        LocalDateTime.now().minusDays(4), "Salary Credit"),
                new Transaction("ACC001", 5000, Transaction.TransactionType.DEBIT, 
                        LocalDateTime.now().minusDays(3), "Online Purchase"),
                new Transaction("ACC003", 120000, Transaction.TransactionType.CREDIT, 
                        LocalDateTime.now().minusDays(2), "Business Payment"),
                new Transaction("ACC002", 15000, Transaction.TransactionType.DEBIT, 
                        LocalDateTime.now().minusDays(1), "Bill Payment"),
                new Transaction("ACC001", 60000, Transaction.TransactionType.DEBIT, 
                        LocalDateTime.now().minusHours(12), "Large Purchase"),
                new Transaction("ACC003", 8000, Transaction.TransactionType.DEBIT, 
                        LocalDateTime.now().minusHours(6), "Shopping"),
                new Transaction("ACC002", 95000, Transaction.TransactionType.CREDIT, 
                        LocalDateTime.now().minusHours(3), "Investment Return"),
                new Transaction("ACC001", 55000, Transaction.TransactionType.DEBIT, 
                        LocalDateTime.now().minusHours(2), "Suspicious Transaction"),
                new Transaction("ACC003", 30000, Transaction.TransactionType.CREDIT, 
                        LocalDateTime.now().minusHours(1), "Refund")
        );

        TransactionAnalyzer analyzer = new TransactionAnalyzer(transactions);

        // Display all transactions
        System.out.println("💳 ALL TRANSACTIONS:");
        System.out.println("-".repeat(80));
        transactions.forEach(t -> System.out.printf("%-8s | %-6s | $%,10.2f | %s%n",
                t.getAccountNumber(), t.getTransactionType(), t.getAmount(),
                t.getDescription()));
        System.out.println();

        // Task 1: Debit transactions
        System.out.println("1️⃣  ALL DEBIT TRANSACTIONS:");
        System.out.println("-".repeat(80));
        List<Transaction> debits = analyzer.findAllDebitTransactions();
        debits.forEach(t -> System.out.printf("   %-8s | $%,10.2f | %s%n",
                t.getAccountNumber(), t.getAmount(), t.getDescription()));
        System.out.println("   Total: " + debits.size() + " transactions");
        System.out.println();

        // Task 2: High value transactions
        System.out.println("2️⃣  HIGH VALUE TRANSACTIONS (> $50,000):");
        System.out.println("-".repeat(80));
        List<Transaction> highValue = analyzer.findHighValueTransactions();
        highValue.forEach(t -> System.out.printf("   %-8s | %-6s | $%,10.2f%n",
                t.getAccountNumber(), t.getTransactionType(), t.getAmount()));
        System.out.println("   Total: " + highValue.size() + " transactions");
        System.out.println();

        // Task 3: Total credited amount
        System.out.println("3️⃣  TOTAL CREDITED AMOUNT:");
        System.out.println("-".repeat(80));
        double totalCredit = analyzer.calculateTotalCreditedAmount();
        System.out.printf("   Total Credits: $%,.2f%n", totalCredit);
        System.out.println();

        // Task 4: Group by type
        System.out.println("4️⃣  TRANSACTIONS GROUPED BY TYPE:");
        System.out.println("-".repeat(80));
        Map<Transaction.TransactionType, List<Transaction>> byType = analyzer.groupTransactionsByType();
        byType.forEach((type, txnList) -> {
            System.out.printf("   %s (%d transactions):%n", type, txnList.size());
            double typeTotal = txnList.stream().mapToDouble(Transaction::getAmount).sum();
            txnList.forEach(t -> System.out.printf("      • %-8s | $%,10.2f%n",
                    t.getAccountNumber(), t.getAmount()));
            System.out.printf("      Total: $%,.2f%n", typeTotal);
            System.out.println();
        });

        // Task 5: Latest transaction
        System.out.println("5️⃣  LATEST TRANSACTION:");
        System.out.println("-".repeat(80));
        analyzer.findLatestTransaction().ifPresent(t ->
                System.out.printf("   %s | %s | $%,.2f | %s%n",
                        t.getAccountNumber(), t.getTransactionType(), 
                        t.getAmount(), t.getDescription()));
        System.out.println();

        // Task 6: Sort by amount
        System.out.println("6️⃣  TRANSACTIONS SORTED BY AMOUNT (Descending):");
        System.out.println("-".repeat(80));
        List<Transaction> sorted = analyzer.sortTransactionsByAmountDesc();
        sorted.forEach(t -> System.out.printf("   $%,10.2f | %-8s | %-6s%n",
                t.getAmount(), t.getAccountNumber(), t.getTransactionType()));
        System.out.println();

        // Task 7: Parallel stream processing
        System.out.println("7️⃣  PARALLEL STREAM PROCESSING:");
        System.out.println("-".repeat(80));
        double totalParallel = analyzer.calculateTotalAmountParallel();
        System.out.printf("   Total Amount (Parallel): $%,.2f%n", totalParallel);
        System.out.println();

        // Advanced: Suspicious transactions
        System.out.println("🚨 SUSPICIOUS TRANSACTIONS (Fraud Detection):");
        System.out.println("-".repeat(80));
        List<Transaction> suspicious = analyzer.findSuspiciousTransactions();
        suspicious.forEach(t -> System.out.printf("   ⚠️  %-8s | $%,10.2f | %s%n",
                t.getAccountNumber(), t.getAmount(), t.getDescription()));
        System.out.println("   Total Suspicious: " + suspicious.size());
        System.out.println();

        // Advanced: Top 5 highest
        System.out.println("🏆 TOP 5 HIGHEST TRANSACTIONS:");
        System.out.println("-".repeat(80));
        List<Transaction> top5 = analyzer.getTop5HighestTransactions();
        int rank = 1;
        for (Transaction t : top5) {
            System.out.printf("   #%d: $%,10.2f | %-8s | %s%n",
                    rank++, t.getAmount(), t.getAccountNumber(), t.getTransactionType());
        }
        System.out.println();

        // Bonus: Account-wise summary
        System.out.println("📊 ACCOUNT-WISE SUMMARY:");
        System.out.println("-".repeat(80));
        Map<String, AccountSummary> accountSummary = analyzer.getAccountWiseSummary();
        accountSummary.forEach((account, summary) -> {
            System.out.printf("   Account: %s%n", account);
            System.out.printf("      Transactions: %d%n", summary.getTotalTransactions());
            System.out.printf("      Total Debit: $%,.2f%n", summary.getTotalDebit());
            System.out.printf("      Total Credit: $%,.2f%n", summary.getTotalCredit());
            System.out.printf("      Balance: $%,.2f%n", summary.getBalance());
            System.out.println();
        });

        // Bonus: Fraud alerts
        System.out.println("🔔 FRAUD ALERTS:");
        System.out.println("-".repeat(80));
        List<FraudAlert> alerts = analyzer.detectFraudPatterns();
        if (alerts.isEmpty()) {
            System.out.println("   ✅ No fraud patterns detected");
        } else {
            alerts.forEach(alert ->
                    System.out.printf("   🚨 %s | %s | Severity: %s | Count: %d%n",
                            alert.getAccountNumber(), alert.getAlertType(),
                            alert.getSeverity(), alert.getTransactionCount()));
        }
        System.out.println();

        System.out.println("=".repeat(80));
        System.out.println("✅ Assignment 3 Demo Completed!");
        System.out.println("=".repeat(80));
    }
}
