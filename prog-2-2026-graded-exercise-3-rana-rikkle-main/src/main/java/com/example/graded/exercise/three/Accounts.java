package com.example.graded.exercise.three;
/**
 * Hello world!
 *
 */
import java.util.ArrayList;

public abstract class Accounts {
    public static ArrayList<Accounts> accountsList = new ArrayList<>();

    private String accountHolderName;
    private String accountNumber;
    private double balance;
    private String accountType;
    private boolean hasLoan;

    public Accounts() {
    }

    public Accounts(String accountHolderName, String accountNumber, double balance, String accountType, boolean hasLoan) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
        this.hasLoan = hasLoan;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public boolean isHasLoan() {
        return hasLoan;
    }

    public boolean getHasLoan() {
        return hasLoan;
    }

    public abstract int calculateRisk();

    @Override
    public String toString() {
        return "Accounts{" +
                "accountHolderName='" + accountHolderName + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", accountType='" + accountType + '\'' +
                ", hasLoan=" + hasLoan +
                '}';
    }
}
