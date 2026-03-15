package com.example.foodrestaurantsystem;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileHandler {

    private static final String FILE_PATH = "transactions.txt";

    public static void saveTransaction(String transactionDetails) {
        try (FileWriter fw = new FileWriter(FILE_PATH, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {


            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String timestamp = now.format(formatter);

            // show in notepad transactions
            out.println("=== TRANSACTION ===");
            out.println("Date/Time: " + timestamp);
            out.println(transactionDetails);
            out.println("==================");
            out.println();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String readAllTransactions() {
        StringBuilder content = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "No transactions yet.";
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content.toString();
    }
}
