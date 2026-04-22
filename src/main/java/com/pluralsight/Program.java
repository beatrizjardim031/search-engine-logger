package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class Program {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {

        try {
            FileWriter fileWriter = new FileWriter("logs.txt"); // creates or opens the output file for writing
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter); // creates the efficient writer

            log("launch", bufferedWriter);

            System.out.print("Enter a search term (X to exit): ");
            String userInput = input.nextLine();


            while (!userInput.equalsIgnoreCase("x")){
                log("search : " + userInput, bufferedWriter);
                System.out.println("Searching for: " + userInput);
                System.out.print("Enter a search term (X to exit): ");
                userInput = input.nextLine();
            }
            log("exit", bufferedWriter);
            bufferedWriter.close();
        } catch (Exception e) {
            System.out.println("Incorrect, try again.");;
        }
    }
    // methods
    public static void log(String action, BufferedWriter bufferedWriter) {
        try {
            LocalDateTime today = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss a");
            String timeStamp = today.format(formatter);
            bufferedWriter.write(timeStamp + " " + action + "\n");
        } catch (IOException e) {
            System.out.println("Incorrect, try again");;
        }

    }
}
