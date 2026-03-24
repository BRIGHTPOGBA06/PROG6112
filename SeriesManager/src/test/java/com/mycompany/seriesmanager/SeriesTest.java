package com.mycompany.seriesmanager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class SeriesTest {

    private Series series;

    @BeforeEach
    public void setUp() {
        series = new Series();
        series.getSeriesList().add(new SeriesModel("101", "Extreme Sports", "12", "10"));
    }

    @Test
    public void TestSearchSeries() {
        SeriesModel result = series.SearchSeries("101");
        assertNotNull(result);
        assertEquals("101", result.SeriesId);
        assertEquals("Extreme Sports", result.SeriesName);
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = series.SearchSeries("999");
        assertNull(result);
    }

    @Test
    public void TestUpdateSeries() {
        boolean updated = series.UpdateSeries("101", "Extreme Sports 2025", "10", "12");
        assertTrue(updated);
        assertEquals("Extreme Sports 2025", series.SearchSeries("101").SeriesName);
    }

    @Test
    public void TestDeleteSeries() {
        boolean deleted = series.DeleteSeries("101");
        assertTrue(deleted);
        assertNull(series.SearchSeries("101"));
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = series.DeleteSeries("999");
        assertFalse(deleted);
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(series.ValidateAge("2"));
        assertTrue(series.ValidateAge("12"));
        assertTrue(series.ValidateAge("18"));
    }

    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse(series.ValidateAge("1"));
        assertFalse(series.ValidateAge("19"));
        assertFalse(series.ValidateAge("32"));
        assertFalse(series.ValidateAge("Ten"));
    }
}

