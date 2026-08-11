package com.example.graded.exercise.three;

import java.util.ArrayList;

public class Transactions {
    public static ArrayList<Transactions> transactionsList = new ArrayList<>();

    private String accountHolderName;
    private String accountNumber;
    private String transactionType;
    private double transactionAmount;
    private String transactionDateTime;
    private String transactionLocation;
    private String transactionCity;
    private String transactionCategory;

    public Transactions() {
    }

    public Transactions(String accountHolderName, String accountNumber, String transactionType, double transactionAmount,
                        String transactionDateTime, String transactionLocation, String transactionCity, String transactionCategory) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.transactionAmount = transactionAmount;
        this.transactionDateTime = transactionDateTime;
        this.transactionLocation = transactionLocation;
        this.transactionCity = transactionCity;
        this.transactionCategory = transactionCategory;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getTransactionAmount() {
        return transactionAmount;
    }

    public String getTransactionDateTime() {
        return transactionDateTime;
    }

    public String getTransactionLocation() {
        return transactionLocation;
    }

    public String getTransactionCity() {
        return transactionCity;
    }

    public String getTransactionCategory() {
        return transactionCategory;
    }

    @Override
    public String toString() {
        return "Transactions{" +
                "accountHolderName='" + accountHolderName + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", transactionType='" + transactionType + '\'' +
                ", transactionAmount=" + transactionAmount +
                ", transactionDateTime='" + transactionDateTime + '\'' +
                ", transactionLocation='" + transactionLocation + '\'' +
                ", transactionCity='" + transactionCity + '\'' +
                ", transactionCategory='" + transactionCategory + '\'' +
                '}';
    }
}
