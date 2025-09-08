/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seriesapp;

import java.util.Scanner;


public class SeriesApp {

    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
        Series seriesApp = new Series();

        // Welcome message
        System.out.println("***************************************");
        System.out.println("Latest Series-2025 ");
        System.out.println("***************************************");

        // User must type 1 to access the program
        while (true) {
            System.out.print("Enter 1 to access the program: ");
            String choice = input.nextLine();

            if (choice.equals("1")) {
                break; // Exit loop when correct input is entered
            } else {
                System.out.println("Invalid input. Please enter 1 to continue.");
            }
        }

        // Menu loop
        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Capture a new TV series");
            System.out.println("2. Search for a TV series");
            System.out.println("3. Update a TV series");
            System.out.println("4. Delete a TV series");
            System.out.println("5. View all series report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String menuChoice = input.nextLine();

            switch (menuChoice) {
                case "1":
                    seriesApp.captureSeries();
                    break;
                case "2":
                    seriesApp.searchSeries();
                    break;
                case "3":
                    seriesApp.updateSeries();
                    break;
                case "4":
                    seriesApp.deleteSeries();
                    break;
                case "5":
                    seriesApp.seriesReport();
                    break;
                case "6":
                    seriesApp.exitSeriesApplication();
                    return; // exit the program
                default:
                    System.out.println("Invalid choice. Please select 1 - 6.");
            }
        }
    }
}
