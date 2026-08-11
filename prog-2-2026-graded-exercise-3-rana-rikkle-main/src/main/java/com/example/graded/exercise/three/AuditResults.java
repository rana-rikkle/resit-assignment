package com.example.graded.exercise.three;

public class AuditResults {
    private String accountNumber;
    private int frequencyRating;
    private int amountRating;
    private int locationRating;
    private int timeRating;
    private int compositeRating;
    private int riskLevel;
    private String riskTitle;
    private String actionToTake;

    public AuditResults() {
    }

    public AuditResults(String accountNumber, int frequencyRating, int amountRating, int locationRating, int timeRating,
                        int compositeRating, int riskLevel, String riskTitle, String actionToTake) {
        this.accountNumber = accountNumber;
        this.frequencyRating = frequencyRating;
        this.amountRating = amountRating;
        this.locationRating = locationRating;
        this.timeRating = timeRating;
        this.compositeRating = compositeRating;
        this.riskLevel = riskLevel;
        this.riskTitle = riskTitle;
        this.actionToTake = actionToTake;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getFrequencyRating() {
        return frequencyRating;
    }

    public int getAmountRating() {
        return amountRating;
    }

    public int getLocationRating() {
        return locationRating;
    }

    public int getTimeRating() {
        return timeRating;
    }

    public int getCompositeRating() {
        return compositeRating;
    }

    public int getRiskLevel() {
        return riskLevel;
    }

    public String getRiskTitle() {
        return riskTitle;
    }

    public String getActionToTake() {
        return actionToTake;
    }

    public void setRiskLevel(int riskLevel) {
        this.riskLevel = riskLevel;
    }

    public void setRiskTitle(String riskTitle) {
        this.riskTitle = riskTitle;
    }

    public void setActionToTake(String actionToTake) {
        this.actionToTake = actionToTake;
    }

    @Override
    public String toString() {
        return "AuditResults{" +
                "accountNumber='" + accountNumber + '\'' +
                ", frequencyRating=" + frequencyRating +
                ", amountRating=" + amountRating +
                ", locationRating=" + locationRating +
                ", timeRating=" + timeRating +
                ", compositeRating=" + compositeRating +
                ", riskLevel=" + riskLevel +
                ", riskTitle='" + riskTitle + '\'' +
                ", actionToTake='" + actionToTake + '\'' +
                '}';
    }
}
