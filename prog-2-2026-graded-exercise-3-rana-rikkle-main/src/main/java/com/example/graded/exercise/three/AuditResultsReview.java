package com.example.graded.exercise.three;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class AuditResultsReview {
    private ArrayList<Transactions> transactionsList = new ArrayList<>();
    private List<Accounts> accountsList = new ArrayList<>();

    public LinkedList<AuditResults> reviewAuditResults(List<Transactions> transactions) {
        if (transactions != null) {
            this.transactionsList = new ArrayList<>(transactions);
        } else {
            this.transactionsList = new ArrayList<>();
        }
        this.accountsList = new Importer().importAccounts("Accounts.txt");

        return generateAuditResults();
    }

    private LinkedList<AuditResults> generateAuditResults() {
        LinkedList<AuditResults> auditResultsForReview = new LinkedList<>();
        Set<String> accountNumbersList = new LinkedHashSet<>();

        for (Transactions txn : transactionsList) {
            if (txn.getAccountNumber() != null && !txn.getAccountNumber().isEmpty()) {
                accountNumbersList.add(txn.getAccountNumber());
            }
        }

        for (String accountNumber : accountNumbersList) {
            AuditResults result = auditTransactions(accountNumber);
            if (result != null) {
                auditResultsForReview.add(result);
            }
        }

        return auditResultsForReview;
    }

    private AuditResults auditTransactions(String accountNumber) {
        int frequencyRating = 0;
        int amountRating = 0;
        int veryLargeTransactionCount = 0;
        int locationRating = 0;
        int oddHourTransactionCount = 0;

        for (Transactions txn : transactionsList) {
            if (!accountNumber.equals(txn.getAccountNumber())) {
                continue;
            }

            frequencyRating++;

            double amount = txn.getTransactionAmount();
            if (amount >= 1000000) {
                veryLargeTransactionCount++;
            } else if (amount > 5000) {
                amountRating += 5;
            }

            if ("International".equalsIgnoreCase(txn.getTransactionCategory())) {
                locationRating += 2;
            }

            LocalDateTime dateTime = tryParseDateTime(txn.getTransactionDateTime());
            if (dateTime != null) {
                int hour = dateTime.getHour();
                if (hour < 6 || hour > 22) {
                    oddHourTransactionCount++;
                }
            }
        }

        if (veryLargeTransactionCount > 1) {
            amountRating += 5;
        }
        int timeRating = oddHourTransactionCount > 1 ? 5 : 0;
        int compositeRating = frequencyRating + amountRating + locationRating + timeRating;

        int accountRisk = getAccountRisk(accountNumber);
        compositeRating += accountRisk;

        RiskEnum risk = mapCompositeToRisk(compositeRating);

        return new AuditResults(
                accountNumber,
                frequencyRating,
                amountRating,
                locationRating,
                timeRating,
                compositeRating,
                risk.getRiskLevel(),
                risk.getRiskTitle(),
                risk.getActionToTake()
        );
    }

    private LocalDateTime tryParseDateTime(String value) {
        if (value == null) {
            return null;
        }
        try {
            return LocalDateTime.parse(value.trim());
        } catch (Exception e) {
            return null;
        }
    }

    private RiskEnum mapCompositeToRisk(int compositeRating) {
        if (compositeRating <= 5) {
            return RiskEnum.NO_RISK;
        }
        if (compositeRating <= 10) {
            return RiskEnum.NEGLIGIBLE_RISK;
        }
        if (compositeRating <= 20) {
            return RiskEnum.LOW_RISK;
        }
        if (compositeRating <= 30) {
            return RiskEnum.MEDIUM_RISK;
        }
        if (compositeRating <= 40) {
            return RiskEnum.HIGH_RISK;
        }
        return RiskEnum.CRITICAL;
    }

    private int getAccountRisk(String accountNumber) {
        for (Accounts acc : accountsList) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc.calculateRisk();
            }
        }
        return 0;
    }
}
