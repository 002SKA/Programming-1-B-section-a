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
    
    // This will hold all the series in memory
    public ArrayList<SeriesModel> seriesList = new ArrayList<>();
    public Scanner input = new Scanner(System.in);

    // Capture a new series
    public void captureSeries() {
        System.out.println("\n--- Capture New TV Series ---");

        System.out.print("Enter Series ID: ");
        String id = input.nextLine();

        System.out.print("Enter Series Name: ");
        String name = input.nextLine();

        String age;
        while (true) {
            System.out.print("Enter Age Restriction (2 - 18): ");
            age = input.nextLine();

            try {
                int ageNum = Integer.parseInt(age);
                if (isAgeValid(ageNum)) {
                    break;
                } else {
                    System.out.println("Invalid age restriction! Must be between 2 and 18.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }

        System.out.print("Enter Number of Episodes: ");
        String episodes = input.nextLine();

        // Save new series to memory
        SeriesModel s = new SeriesModel(id, name, age, episodes);
        seriesList.add(s);

        System.out.println("Series details saved successfully!");
    }

    // Search for a series
    public void searchSeries() {
        System.out.print("\nEnter Series ID to search: ");
        String id = input.nextLine();

        SeriesModel result = findSeriesById(id);
        if (result != null) {
            System.out.println("Series Found:");
            printSeries(result);
        } else {
            System.out.println("No series found with ID: " + id);
        }
    }

    // Update a series
    public void updateSeries() {
        System.out.print("\nEnter Series ID to update: ");
        String id = input.nextLine();

        SeriesModel s = findSeriesById(id);
        if (s != null) {
            System.out.print("Enter new Series Name: ");
            s.seriesName = input.nextLine();

            while (true) {
                System.out.print("Enter new Age Restriction (2 - 18): ");
                String newAge = input.nextLine();

                try {
                    int ageNum = Integer.parseInt(newAge);
                    if (isAgeValid(ageNum)) {
                        s.seriesAge = newAge;
                        break;
                    } else {
                        System.out.println("Invalid age restriction! Must be between 2 and 18.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter a number.");
                }
            }

            System.out.print("Enter new Number of Episodes: ");
            s.seriesNumberOfEpisodes = input.nextLine();

            System.out.println("Series updated successfully!");
        } else {
            System.out.println("No series found with ID: " + id);
        }
    }

    // Delete a series
    public void deleteSeries() {
        System.out.print("\nEnter Series ID to delete: ");
        String id = input.nextLine();

        boolean deleted = deleteSeriesById(id);
        if (deleted) {
            System.out.println("Series deleted successfully!");
        } else {
            System.out.println("No series found with ID: " + id);
        }
    }

    // View report of all series
    public void seriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }

        System.out.println("\n--- SERIES REPORT ---");

        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel s = seriesList.get(i);

            int order = i + 1;
            String position;
            if (order == 1) {
                position = "1st Series";
            } else if (order == 2) {
                position = "2nd Series";
            } else if (order == 3) {
                position = "3rd Series";
            } else {
                position = order + "th Series";
            }

            System.out.println(position + ":");
            printSeries(s);
            System.out.println("--------------------------");
        }

        System.out.println("Total number of series: " + seriesList.size());
    }

    // Exit the application
    public void exitSeriesApplication() {
        System.out.println("Exiting TV Series Management System. Goodbye!");
        System.exit(0);
    }

    

    // Find series by ID
    public SeriesModel findSeriesById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.seriesId.equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    // Validate age restriction
    public boolean isAgeValid(int age) {
        return age >= 2 && age <= 18;
    }

    // Delete series by ID
    public boolean deleteSeriesById(String id) {
        SeriesModel s = findSeriesById(id);
        if (s != null) {
            seriesList.remove(s);
            return true;
        }
        return false;
    }

    // Print details of one series
    private void printSeries(SeriesModel s) {
        System.out.println("ID: " + s.seriesId);
        System.out.println("Name: " + s.seriesName);
        System.out.println("Age Restriction: " + s.seriesAge);
        System.out.println("Episodes: " + s.seriesNumberOfEpisodes);
    }
}