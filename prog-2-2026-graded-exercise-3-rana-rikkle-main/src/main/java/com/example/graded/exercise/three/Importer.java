package com.example.graded.exercise.three;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Importer {
    private ArrayList<Accounts> accountsList = new ArrayList<>();
    private ArrayList<Transactions> transactionsList = new ArrayList<>();

    public List<Accounts> importAccounts(String filepath) {
        accountsList = new ArrayList<>();
        Accounts.accountsList = new ArrayList<>();
        CheckingAccounts.checkingAccountsList = new ArrayList<>();
        SavingsAccounts.savingsAccountsList = new ArrayList<>();
        Set<String> importedAccountNumbers = new HashSet<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);
                if (parts.length != 5) {
                    continue;
                }

                String name = parts[0].trim();
                String accountNumber = parts[1].trim();
                if (accountNumber.isEmpty() || importedAccountNumbers.contains(accountNumber)) {
                    continue;
                }

                double balance;
                try {
                    balance = Double.parseDouble(parts[2].trim());
                } catch (NumberFormatException e) {
                    continue;
                }

                String type = parts[3].trim();
                String hasLoanValue = parts[4].trim();
                if (!"true".equalsIgnoreCase(hasLoanValue) && !"false".equalsIgnoreCase(hasLoanValue)) {
                    continue;
                }
                boolean hasLoan = Boolean.parseBoolean(hasLoanValue);

                Accounts account;
                if ("Savings".equalsIgnoreCase(type)) {
                    account = new SavingsAccounts(name, accountNumber, balance, type, hasLoan);
                    SavingsAccounts.savingsAccountsList.add((SavingsAccounts) account);
                } else if ("Checking".equalsIgnoreCase(type)) {
                    account = new CheckingAccounts(name, accountNumber, balance, type, hasLoan);
                    CheckingAccounts.checkingAccountsList.add((CheckingAccounts) account);
                } else {
                    account = new UnknownAccounts(name, accountNumber, balance, type, hasLoan);
                }

                accountsList.add(account);
                Accounts.accountsList.add(account);
                importedAccountNumbers.add(accountNumber);
            }
        } catch (IOException e) {
            System.out.println("Unable to import accounts from " + filepath + ": " + e.getMessage());
        }

        return accountsList;
    }

    public List<Transactions> importTransactions(String filepath) {
        transactionsList = new ArrayList<>();
        Transactions.transactionsList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);
                if (parts.length != 8) {
                    continue;
                }

                String name = parts[0].trim();
                String accountNumber = parts[1].trim();
                String type = parts[2].trim();
                if (accountNumber.isEmpty()) {
                    continue;
                }

                double amount;
                try {
                    amount = Double.parseDouble(parts[3].trim());
                } catch (NumberFormatException e) {
                    continue;
                }

                String dateTime = parts[4].trim();
                String location = parts[5].trim();
                String city = parts[6].trim();
                String category = parts[7].trim();

                Transactions txn = new Transactions(name, accountNumber, type, amount, dateTime, location, city, category);
                transactionsList.add(txn);
                Transactions.transactionsList.add(txn);
            }
        } catch (IOException e) {
            System.out.println("Unable to import transactions from " + filepath + ": " + e.getMessage());
        }

        return transactionsList;
    }
}
