package com.example.graded.exercise.three;

public class UnknownAccounts extends Accounts {
    public UnknownAccounts() {
        super();
    }

    public UnknownAccounts(String accountHolderName, String accountNumber, double balance, String accountType, boolean hasLoan) {
        super(accountHolderName, accountNumber, balance, accountType, hasLoan);
    }

    @Override
    public int calculateRisk() {
        return 0;
    }
}
