package com.mycompany.seriesmanager;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public ArrayList<SeriesModel> getSeriesList() {
        return seriesList;
    }

    // Capture a new series
    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            if (ValidateAge(age)) break;
            System.out.println("You have entered an incorrect series age!!! Please re-enter.");
        }

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
    }

    // Search
    public SeriesModel SearchSeries(String id) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) return s;
        }
        return null;
    }

    // Update
    public boolean UpdateSeries(String id, String newName, String newAge, String newEpisodes) {
        SeriesModel s = SearchSeries(id);
        if (s != null) {
            s.SeriesName = newName;
            s.SeriesAge = newAge;
            s.SeriesNumberOfEpisodes = newEpisodes;
            return true;
        }
        return false;
    }

    // Delete
    public boolean DeleteSeries(String id) {
        SeriesModel s = SearchSeries(id);
        if (s != null) {
            seriesList.remove(s);
            return true;
        }
        return false;
    }

    // Report
    public void PrintReport() {
        System.out.println("SERIES REPORT");
        for (SeriesModel s : seriesList) {
            System.out.println("ID: " + s.SeriesId + " | Name: " + s.SeriesName +
                               " | Age: " + s.SeriesAge + " | Episodes: " + s.SeriesNumberOfEpisodes);
        }
    }

    // Age validation
    public boolean ValidateAge(String age) {
        try {
            int a = Integer.parseInt(age);
            return a >= 2 && a <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}


