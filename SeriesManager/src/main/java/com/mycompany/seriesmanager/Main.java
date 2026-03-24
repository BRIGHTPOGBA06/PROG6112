package com.mycompany.seriesmanager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Series series = new Series();
        Scanner scanner = new Scanner(System.in);

        System.out.println("LATEST SERIES - 2026");
        System.out.println("***************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");

        String choice = scanner.nextLine();
        if (!choice.equals("1")) return;

        while (true) {
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series");
            System.out.println("(2) Search for a series");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series");
            System.out.println("(5) Print series report - 2026");
            System.out.println("(6) Exit Application");

            String option = scanner.nextLine();
            switch (option) {
                case "1": series.CaptureSeries(); break;
                case "2":
                    System.out.print("Enter series id to search: ");
                    String id = scanner.nextLine();
                    SeriesModel found = series.SearchSeries(id);
                    if (found != null) {
                        System.out.println("Series ID: " + found.SeriesId);
                        System.out.println("Series Name: " + found.SeriesName);
                        System.out.println("Series Age Restriction: " + found.SeriesAge);
                        System.out.println("Series Number of Episodes: " + found.SeriesNumberOfEpisodes);
                    } else {
                        System.out.println("Series with Series Id: " + id + " was not found");
                    }
                    break;
                case "3":
                    System.out.print("Enter series id to update: ");
                    String uid = scanner.nextLine();
                    System.out.print("Enter new series name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new age restriction: ");
                    String newAge = scanner.nextLine();
                    System.out.print("Enter new number of episodes: ");
                    String newEpisodes = scanner.nextLine();
                    if (series.UpdateSeries(uid, newName, newAge, newEpisodes)) {
                        System.out.println("Series updated successfully!");
                    } else {
                        System.out.println("Series not found!");
                    }
                    break;
                case "4":
                    System.out.print("Enter series id to delete: ");
                    String did = scanner.nextLine();
                    if (series.DeleteSeries(did)) {
                        System.out.println("Series deleted successfully!");
                    } else {
                        System.out.println("Series not found!");
                    }
                    break;
                case "5": series.PrintReport(); break;
                case "6": return;
                default: System.out.println("Invalid option."); break;
            }
        }
    }
}


