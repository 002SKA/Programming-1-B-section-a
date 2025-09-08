/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seriesapp;

import java.util.Scanner;


public class SeriesApp {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        Series seriesApp = new Series();

        // Require user to enter 1 to start program
        String startOption = "";
        System.out.println("LATEST SERIES- 2025");
        System.out.println("**************************");

        while (!startOption.equals("1")) {
            System.out.print("Enter (1) to access the program: ");
            startOption = input.nextLine();
            if (!startOption.equals("1")) {
                System.out.println("Invalid option. Please enter 1.");
            }
        }

        // Main menu loop
        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Capture a new TV series");
            System.out.println("2. Search for a TV series");
            System.out.println("3. Update a TV series");
            System.out.println("4. Delete a TV series");
            System.out.println("5. View all series report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String choice = input.nextLine();

            switch (choice) {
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
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-6.");
            }
        }
    
    }
}
