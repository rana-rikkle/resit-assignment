package com.example.graded.exercise.three;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Auditor {
    private LinkedList<AuditResults> auditResultsList = new LinkedList<>();
    private final Importer importer = new Importer();
    private List<Accounts> accountsList = importer.importAccounts("Accounts.txt");
    private List<Transactions> transactionsList = importer.importTransactions("Transactions.txt");
    private final AuditResultsReview auditResultsReview = new AuditResultsReview();

    private int compositeRating;
    private String riskTitle;
    private String actionToTake;

    public Auditor() {
    }

    public int getCompositeRating() {
        return compositeRating;
    }

    public String getRiskTitle() {
        return riskTitle;
    }

    public String getActionToTake() {
        return actionToTake;
    }

    public void startAudit() {
        System.out.println("Welcome to the Bank of Orion Risk Audit System. Following accounts are available for audit:");
        for (Accounts acc : accountsList) {
            System.out.println(acc.getAccountHolderName() + " - " + acc.getAccountNumber());
        }

        System.out.println("If you want to audit a single account, type 1.");
        System.out.println("If you want to manage audit all accounts, type 2.");
        System.out.println("To EXIT the Bank of Oriona Risk Audit System, type 3.");
        System.out.print("Enter your choice: ");

        Scanner scanner = new Scanner(System.in);
        String choiceInput = readLine(scanner);
        if (choiceInput == null) {
            System.out.println("No menu choice entered.");
            return;
        }

        if ("1".equals(choiceInput)) {
            System.out.print("Enter account number: ");
            String accountNumber = readLine(scanner);
            if (accountNumber == null || accountNumber.isEmpty()) {
                System.out.println("Invalid account number.");
                return;
            }

            boolean exists = false;
            for (Accounts acc : accountsList) {
                if (acc.getAccountNumber().equals(accountNumber)) {
                    exists = true;
                    break;
                }
            }

            if (exists) {
                AuditResults result = performAudit(accountNumber, transactionsList);
                if (result != null) {
                    auditResultsList.add(result);
                }
            } else {
                System.out.println("Account number not found.");
            }
        } else if ("2".equals(choiceInput)) {
            auditResultsList = auditResultsReview.reviewAuditResults(transactionsList);
        } else if ("3".equals(choiceInput)) {
            System.out.println("Thank you for using the Bank of Orion Risk Audit System");
            return;
        } else {
            System.out.println("Invalid menu choice.");
            return;
        }

        System.out.print("Would you like to save the audit results in a report format? (yes/no): ");
        String saveChoice = readLine(scanner);
        if ("yes".equalsIgnoreCase(saveChoice)) {
            RiskReport report = new RiskReport();
            report.generateRiskReport(auditResultsList, "RiskReport.txt");
        }
    }

    public void auditTransactions(String accountNumber) {
        AuditResults result = performAudit(accountNumber, transactionsList);
        if (result != null) {
            this.compositeRating = result.getCompositeRating();
            this.riskTitle = result.getRiskTitle();
            this.actionToTake = result.getActionToTake();
        }
    }

    private AuditResults performAudit(String accountNumber, List<Transactions> transactions) {
        int frequencyRating = 0;
        int amountRating = 0;
        int veryLargeTransactionCount = 0;
        int locationRating = 0;
        int oddHourTransactionCount = 0;

        for (Transactions txn : transactions) {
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
        int baseCompositeRating = frequencyRating + amountRating + locationRating + timeRating;

        RiskEvaluation evaluation = evaluateRiskLevel(baseCompositeRating, accountNumber);

        this.compositeRating = evaluation.compositeRating;
        this.riskTitle = evaluation.risk.getRiskTitle();
        this.actionToTake = evaluation.risk.getActionToTake();

        return new AuditResults(
                accountNumber,
                frequencyRating,
                amountRating,
                locationRating,
                timeRating,
                evaluation.compositeRating,
                evaluation.risk.getRiskLevel(),
                evaluation.risk.getRiskTitle(),
                evaluation.risk.getActionToTake()
        );
    }

    private RiskEvaluation evaluateRiskLevel(int compositeRating, String accountNumber) {
        int updatedComposite = compositeRating;
        int accountRisk = 0;

        for (Accounts acc : accountsList) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                accountRisk = acc.calculateRisk();
                break;
            }
        }

        updatedComposite += accountRisk;
        RiskEnum risk = mapCompositeToRisk(updatedComposite);
        return new RiskEvaluation(updatedComposite, risk);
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

    private String readLine(Scanner scanner) {
        try {
            if (scanner.hasNextLine()) {
                return scanner.nextLine().trim();
            }
        } catch (Exception e) {
            return null;
        }
        return null;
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

    private static class RiskEvaluation {
        private final int compositeRating;
        private final RiskEnum risk;

        private RiskEvaluation(int compositeRating, RiskEnum risk) {
            this.compositeRating = compositeRating;
            this.risk = risk;
        }
    }
}
