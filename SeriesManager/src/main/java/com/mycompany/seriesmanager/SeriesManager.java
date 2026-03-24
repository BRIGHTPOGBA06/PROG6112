package com.mycompany.seriesmanager;

import java.util.ArrayList;

public class SeriesManager{
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();

    // Allow tests to access the list
    public ArrayList<SeriesModel> getSeriesList() {
        return seriesList;
    }

    // Search for a series by ID
    public SeriesModel SearchSeries(String id) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                return s;
            }
        }
        return null;
    }

    // Update series details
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

    // Delete a series
    public boolean DeleteSeries(String id) {
        SeriesModel s = SearchSeries(id);
        if (s != null) {
            seriesList.remove(s);
            return true;
        }
        return false;
    }

    // Validate age restriction
    public boolean ValidateAge(String age) {
        try {
            int a = Integer.parseInt(age);
            return a >= 2 && a <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}



