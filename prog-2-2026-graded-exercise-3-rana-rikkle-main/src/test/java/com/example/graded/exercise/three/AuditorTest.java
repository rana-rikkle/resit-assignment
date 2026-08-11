package com.example.graded.exercise.three;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class AuditorTest {
    List<Accounts> accountsList = new ArrayList<>();
    List<Transactions> transactions = new ArrayList<>();

    private final Random rand = new Random();

    private void generateAccountsFile(int n) throws Exception {

        BufferedWriter writer = new BufferedWriter(new FileWriter("TestAccounts.txt"));
        Random rand = new Random();

        for (int i = 0; i < n; i++) {

            String name = "User" + i;
            String accNum = "A" + i;
            double balance = rand.nextDouble() * 10000;

            String type = rand.nextBoolean() ? "Savings" : "Checking";
            boolean loan = rand.nextBoolean();

            writer.write(name + "," + accNum + "," + balance + "," + type + "," + loan);
            writer.newLine();
        }

        writer.close();
    }

    private void generateTransactionsFile(int n, int accountsCount) throws Exception {

        BufferedWriter writer = new BufferedWriter(new FileWriter("TestTransactions.txt"));
        Random rand = new Random();

        for (int i = 0; i < n; i++) {

            String name = "User" + rand.nextInt(accountsCount);
            String accNum = "A" + rand.nextInt(accountsCount);

            String type = rand.nextBoolean() ? "DEBIT" : "CREDIT";
            double amount = rand.nextDouble() * 10000;

            LocalDateTime time = LocalDateTime.now().minusHours(rand.nextInt(100));

            String location = "POS";
            String city = "City" + rand.nextInt(5);
            String category = rand.nextBoolean() ? "Domestic" : "International";

            writer.write(name + "," + accNum + "," + type + "," + amount + "," +
                    time + "," + location + "," + city + "," + category);

            writer.newLine();
        }

        writer.close();
    }

    private String getRandomAccountNumber() {
        Importer importer = new Importer();

        accountsList = importer.importAccounts("TestAccounts.txt");

        String randAccountNumber = accountsList.get(rand.nextInt(accountsList.size())).getAccountNumber();  
    
        return randAccountNumber;
    }

    


    // Testing import functionality of the Importer class - 2 points
    @Test
    public void testImporterReadsFile() throws Exception {

        Importer importer = new Importer();

        
        accountsList = importer.importAccounts("TestAccounts.txt");
        transactions = importer.importTransactions("TestTransactions.txt");

        assertNotNull(accountsList);
        assertTrue(accountsList.size() > 0);

        assertNotNull(transactions);
        assertTrue(transactions.size() > 0);

        for (Accounts acc : accountsList) {
            assertNotNull(acc);
            assertNotNull(acc.getAccountNumber());
        }

        for (Transactions txn : transactions) {
            assertNotNull(txn);
            assertNotNull(txn.getAccountNumber());
        }
    }



    @Test
    public void testInheritanceFromImporter() throws Exception {

        generateAccountsFile(10);

        Importer importer = new Importer();
        List<Accounts> accounts = importer.importAccounts("TestAccounts.txt");

        boolean foundSavings = false;
        boolean foundChecking = false;

        for (Accounts acc : accounts) {

            String className = acc.getClass().getSimpleName();

            if (className.contains("Savings")) foundSavings = true;
            if (className.contains("Checking")) foundChecking = true;
        }

        assertTrue(foundSavings, "SavingsAccounts not created");
        assertTrue(foundChecking, "CheckingAccounts not created");
    }

     @Test
    public void testPolymorphicRiskCalculation() throws Exception {

        generateAccountsFile(8);

        Importer importer = new Importer();
        List<Accounts> accounts = importer.importAccounts("TestAccounts.txt");

        Set<Integer> risks = new HashSet<>();

        for (Accounts acc : accounts) {
            int risk = acc.calculateRisk();
            risks.add(risk);
        }
        assertTrue(risks.size() >= 1);
    }

    @Test
    public void testAuditExecution() throws Exception {

        generateAccountsFile(5);
        generateTransactionsFile(20, 5);

        Auditor auditor = new Auditor();

        String testAccount = "A1";

        auditor.auditTransactions(testAccount);

        assertTrue(auditor.getCompositeRating() >= 0);
        assertNotNull(auditor.getRiskTitle());
    }

    @Test
    void testAuditResultsMutationRandom() {

        AuditResults result = new AuditResults(
                getRandomAccountNumber(),
                rand.nextInt(10),
                rand.nextInt(10),
                rand.nextInt(10),
                rand.nextInt(10),
                rand.nextInt(50),
                rand.nextInt(5),
                "Test",
                "TestAction"
        );

        int newRisk = rand.nextInt(6);
        String newTitle = "Updated-" + rand.nextInt(1000);
        String newAction = "Action-" + rand.nextInt(1000);

        result.setRiskLevel(newRisk);
        result.setRiskTitle(newTitle);
        result.setActionToTake(newAction);

        assertEquals(newRisk, result.getRiskLevel());
        assertEquals(newTitle, result.getRiskTitle());
        assertEquals(newAction, result.getActionToTake());
    }


    @Test
    public void testUsingRandomExistingTransaction() throws Exception {

        generateTransactionsFile(20, 5);

        Importer importer = new Importer();
        List<Transactions> transactions = importer.importTransactions("TestTransactions.txt");

        assertFalse(transactions.isEmpty());

        
        Random rand = new Random();
        Transactions randomTransaction = transactions.get(rand.nextInt(transactions.size()));

        String accountNumber = randomTransaction.getAccountNumber();

        
        String input = "1\n6\n";
        InputStream originalIn = System.in;
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        try {
            AuditResultsReview review = new AuditResultsReview();
            List<AuditResults> results = review.reviewAuditResults(transactions);

            assertNotNull(results);

            boolean found = false;

            for (AuditResults r : results) {
                if (r.getAccountNumber().equals(accountNumber)) {
                    found = true;
                    break;
                }
            }

            assertTrue(found);

        } finally {
            System.setIn(originalIn);
        }
    }

    @Test
    public void testRiskReportGeneration() throws IOException {

        List<AuditResults> results = new ArrayList<>();
        String randomAccountNumber = getRandomAccountNumber();
        int randomFrequencyRating = rand.nextInt(10);
        int randomAmountRating = rand.nextInt(10000);
        int randomLocationRating = rand.nextInt(10);
        int randomTimeRating = rand.nextInt(10);
        int randomCompositeRating = rand.nextInt(50, 100);
        int randomRiskLevel = rand.nextInt(5);
        String randomRiskTitle = "Risk-" + rand.nextInt(1000);
        String randomAction = "Action-" + rand.nextInt(1000);


        results.add(new AuditResults(
                randomAccountNumber,
                randomFrequencyRating,
                randomAmountRating,
                randomLocationRating,
                randomTimeRating,
                randomCompositeRating,
                randomRiskLevel,
                randomRiskTitle,
                randomAction
        ));

        RiskReport report = new RiskReport();
        report.generateRiskReport(results, "TestRiskReport.txt");

        File file = new File("TestRiskReport.txt");

        /*StringBuilder testString = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(savedTestFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                testString.append(line).append(System.lineSeparator());
            }
        } */
        assertTrue(file.exists(), "RiskReport.txt should exist");
        assertTrue(file.length() > 0, "RiskReport.txt should not be empty");

        StringBuilder testString = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader("TestRiskReport.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                testString.append(line).append(System.lineSeparator());
            }
        }

        String content = testString.toString();
    
        assertTrue(content.contains(randomAccountNumber), "Missing account number");
        assertTrue(content.contains(randomRiskTitle), "Missing risk title");
        assertTrue(content.contains(randomAction), "Missing action to take");
        assertTrue(content.contains(String.valueOf(randomCompositeRating)), "Missing composite rating");
        assertTrue(content.contains(String.valueOf(randomRiskLevel)), "Missing risk level");
        
    }
    
    
    /* @Test
    public void testGenerateAuditResultsViaMenu() throws Exception {

        String simulatedInput = "1\n6\n";
        InputStream originalIn = System.in;
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        try {

            List<Transactions> transactions = new ArrayList<>();
            Random rand = new Random();

            int numTransactions = 5 + rand.nextInt(5);

            Set<String> accountNumbers = new HashSet<>();

            for (int i = 0; i < numTransactions; i++) {

                String accountNumber = "A" + rand.nextInt(3); 
                accountNumbers.add(accountNumber);

                String name = "User" + rand.nextInt(100);
                String type = rand.nextBoolean() ? "DEBIT" : "CREDIT";
                double amount = rand.nextDouble() * 10000;

                LocalDateTime timestamp = LocalDateTime.now()
                        .minusHours(rand.nextInt(100))
                        .minusMinutes(rand.nextInt(60));

                String location = "POS";
                String city = "City" + rand.nextInt(5);
                String category = rand.nextBoolean() ? "Domestic" : "International";

                transactions.add(new Transactions(
                        name,
                        accountNumber,
                        type,
                        amount,
                        timestamp.toString(),
                        location,
                        city,
                        category
                ));
            }

            
            AuditResultsReview review = new AuditResultsReview();
            List<AuditResults> results = review.reviewAuditResults(transactions);

            

            assertNotNull(results);


            assertTrue(results.size() >= 0);


            for (AuditResults result : results) {
                assertNotNull(result.getAccountNumber());
                assertNotNull(result.getRiskTitle());
            }

        } finally {
            System.setIn(originalIn);
        }
    }

    @Test
    public void testRiskReportGeneration() throws Exception {

        List<AuditResults> results = new ArrayList<>();

        results.add(new AuditResults("A1", 1, 2, 3, 4, 10, 2, "LOW", "Monitor"));

        RiskReport report = new RiskReport();
        report.generateRiskReport(results);

        File file = new File("RiskReport.txt");
        String content = Files.readString(file.toPath());

        assertTrue(file.exists());
        assertTrue(file.length() > 0);

        assertTrue(content.contains("A1"), "File should contain account number A1");
        assertTrue(content.contains("LOW"), "File should contain risk level LOW");
        assertTrue(content.contains("Monitor"), "File should contain recommendation Monitor");

    } */

    @Test
    public void testFullPipeline() throws Exception {

        generateAccountsFile(6);
        generateTransactionsFile(30, 6);

        Auditor auditor = new Auditor();

        auditor.auditTransactions("A2");

        assertTrue(auditor.getCompositeRating() >= 0);
        assertNotNull(auditor.getRiskTitle());
    }

    @Test
    public void testMultipleRunsStability() throws Exception {

        for (int i = 0; i < 3; i++) {

            generateAccountsFile(5 + i);
            generateTransactionsFile(20 + i * 5, 5 + i);

            Auditor auditor = new Auditor();
            auditor.auditTransactions("A0");

            assertTrue(auditor.getCompositeRating() >= 0);
        }
    }

}
