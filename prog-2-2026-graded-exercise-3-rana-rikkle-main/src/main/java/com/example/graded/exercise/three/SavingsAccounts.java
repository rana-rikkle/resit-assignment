package com.example.graded.exercise.three;

import java.util.ArrayList;

public class SavingsAccounts extends Accounts {
    public static final int accountRisk = 5;
    public static ArrayList<SavingsAccounts> savingsAccountsList = new ArrayList<>();

    public SavingsAccounts() {
        super();
    }

    public SavingsAccounts(String accountHolderName, String accountNumber, double balance, String accountType, boolean hasLoan) {
        super(accountHolderName, accountNumber, balance, accountType, hasLoan);
    }

    @Override
    public int calculateRisk() {
        return accountRisk;
    }
}
