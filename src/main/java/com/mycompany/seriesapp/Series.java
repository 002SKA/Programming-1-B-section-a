/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seriesapp;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
class Series {
    public ArrayList<SeriesModel> seriesList = new ArrayList<>();
    public Scanner input = new Scanner(System.in);

    // Default constructor (needed so we can call new Series(); in main)
    public Series() {
    }

    // 1. Capture a new series
    public void captureSeries() {
        System.out.println("\n--- Capture New TV Series ---");

        System.out.print("Enter Series ID: ");
        String id = input.nextLine();

        System.out.print("Enter Series Name: ");
        String name = input.nextLine();

        // Validate age restriction between 2 and 18
        String age;
        while (true) {
            System.out.print("Enter Age Restriction (2 - 18): ");
            age = input.nextLine();
            try {
                int ageNum = Integer.parseInt(age);
                if (ageNum >= 2 && ageNum <= 18) {
                    break;
                } else {
                    System.out.println("Age must be between 2 and 18.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter numbers only.");
            }
        }

        System.out.print("Enter Number of Episodes: ");
        String episodes = input.nextLine();

        // Save into ArrayList
        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series details saved successfully.");
    }

    // 2. Search for a series by ID
    public void searchSeries() {
        System.out.println("\n--- Search TV Series ---");
        System.out.print("Enter Series ID: ");
        String id = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.seriesId.equalsIgnoreCase(id)) {
                System.out.println("Series Found!");
                System.out.println("ID: " + s.seriesId);
                System.out.println("Name: " + s.seriesName);
                System.out.println("Age Restriction: " + s.seriesAge);
                System.out.println("Episodes: " + s.seriesNumberOfEpisodes);
                return;
            }
        }
        System.out.println("No series data found for ID: " + id);
    }

    // 3. Update a series
    public void updateSeries() {
        System.out.println("\n--- Update TV Series ---");
        System.out.print("Enter Series ID to update: ");
        String id = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.seriesId.equalsIgnoreCase(id)) {
                System.out.print("Enter New Name: ");
                s.seriesName = input.nextLine();

                // Validate age restriction
                while (true) {
                    System.out.print("Enter New Age Restriction (2 - 18): ");
                    String age = input.nextLine();
                    try {
                        int ageNum = Integer.parseInt(age);
                        if (ageNum >= 2 && ageNum <= 18) {
                            s.seriesAge = age;
                            break;
                        } else {
                            System.out.println("Age must be between 2 and 18.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter numbers only.");
                    }
                }

                System.out.print("Enter New Number of Episodes: ");
                s.seriesNumberOfEpisodes = input.nextLine();

                System.out.println("Series updated successfully.");
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    // 4. Delete a series
    public void deleteSeries() {
        System.out.println("\n--- Delete TV Series ---");
        System.out.print("Enter Series ID to delete: ");
        String id = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.seriesId.equalsIgnoreCase(id)) {
                System.out.print("Are you sure you want to delete this series? (yes/no): ");
                String confirm = input.nextLine();
                if (confirm.equalsIgnoreCase("yes")) {
                    seriesList.remove(s);
                    System.out.println("Series deleted successfully.");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    // 5. View report of all series
    public void seriesReport() {
        System.out.println("\n--- Series Report ---");
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }
        for (SeriesModel s : seriesList) {
            System.out.println("ID: " + s.seriesId);                    
            System.out.println("Episodes: " + s.seriesNumberOfEpisodes);
            System.out.println("Name: " + s.seriesName);
            System.out.println("Age: " + s.seriesAge);
        } 
        
        
    }

    // 6. Exit program
    public void exitSeriesApplication() {
        System.out.println("Exiting application. Goodbye!");
        System.exit(0);
    }
}
