package com.pluralsight;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SearchEngine {
    public static void logAction(String actionDescription) {
        LocalDateTime currentDateTime = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);

        String logLine = formattedDateTime + " " + actionDescription;

        try {
            FileWriter fileWriter = new FileWriter("logs.txt", true);
            PrintWriter printWriter = new PrintWriter(fileWriter);
            printWriter.println(logLine);
            printWriter.close();
        } catch (Exception error) {
            System.out.println("Error writing to log file: " + error.getMessage());
        }

    }

    public static void main(String[] args) {
        Scanner myscanner = new Scanner(System.in);
        String userInput = "";
        logAction("launch");

        while (true) {
            System.out.println("Enter a search term (X to exit):");

            userInput = myscanner.nextLine();

            if (userInput.equals("x")) {
                logAction("exit");
                System.out.println("Goodbye.");

                break;
            }
            logAction("search : " + userInput);
        }
        myscanner.close();
    }


}
