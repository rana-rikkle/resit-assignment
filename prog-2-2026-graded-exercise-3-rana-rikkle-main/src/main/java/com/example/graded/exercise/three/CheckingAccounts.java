package com.example.graded.exercise.three;

import java.util.ArrayList;

public class CheckingAccounts extends Accounts {
    public static final int accountRisk = 15;
    public static ArrayList<CheckingAccounts> checkingAccountsList = new ArrayList<>();

    public CheckingAccounts() {
        super();
    }

    public CheckingAccounts(String accountHolderName, String accountNumber, double balance, String accountType, boolean hasLoan) {
        super(accountHolderName, accountNumber, balance, accountType, hasLoan);
    }

    @Override
    public int calculateRisk() {
        return accountRisk;
    }
}
