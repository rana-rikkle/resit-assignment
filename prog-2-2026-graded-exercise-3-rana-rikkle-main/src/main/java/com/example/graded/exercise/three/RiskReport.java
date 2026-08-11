package com.example.graded.exercise.three;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class RiskReport {
    private LinkedList<AuditResults> auditResultsList = new LinkedList<>();

    public void generateRiskReport(List<AuditResults> auditResults, String filepath) {
        if (auditResults == null) {
            this.auditResultsList = new LinkedList<>();
        } else {
            this.auditResultsList = new LinkedList<>(auditResults);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filepath))) {
            for (AuditResults result : auditResultsList) {
                writer.write("Account Number: " + result.getAccountNumber());
                writer.newLine();
                writer.write("Frequency Rating: " + result.getFrequencyRating());
                writer.newLine();
                writer.write("Amount Rating: " + result.getAmountRating());
                writer.newLine();
                writer.write("Location Rating: " + result.getLocationRating());
                writer.newLine();
                writer.write("Time Rating: " + result.getTimeRating());
                writer.newLine();
                writer.write("Composite Rating: " + result.getCompositeRating());
                writer.newLine();
                writer.write("Risk Level: " + result.getRiskLevel());
                writer.newLine();
                writer.write("Risk Title: " + result.getRiskTitle());
                writer.newLine();
                writer.write("Action To Take: " + result.getActionToTake());
                writer.newLine();
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
