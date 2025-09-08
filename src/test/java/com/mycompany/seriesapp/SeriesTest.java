/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.seriesapp;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class SeriesTest {

      private Series seriesApp;

    @BeforeEach
    void setUp() {
        seriesApp = new Series();
        // preload one series for testing
        seriesApp.seriesList.add(new SeriesModel("S1", "Game of Codes", "16", "12"));
    }

    @Test
    void TestSearchSeries() {
        SeriesModel result = seriesApp.findSeriesById("S1");
        assertNotNull(result, "Series should be found");
        assertEquals("Game of Codes", result.seriesName);
    }

    @Test
    void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = seriesApp.findSeriesById("S999");
        assertNull(result, "Series should not be found");
    }

    @Test
    void TestUpdateSeries() {
        SeriesModel s = seriesApp.findSeriesById("S1");
        assertNotNull(s, "Series should exist before updating");

        s.seriesName = "Updated Show";
        s.seriesAge = "15";
        s.seriesNumberOfEpisodes = "20";

        assertEquals("Updated Show", s.seriesName);
        assertEquals("15", s.seriesAge);
        assertEquals("20", s.seriesNumberOfEpisodes);
    }

    @Test
    void TestDeleteSeries() {
        boolean deleted = seriesApp.deleteSeriesById("S1");
        assertTrue(deleted, "Series should be deleted");
        assertNull(seriesApp.findSeriesById("S1"), "Series should no longer exist");
    }

    @Test
    void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = seriesApp.deleteSeriesById("S999");
        assertFalse(deleted, "Deleting non-existing series should return false");
    }

    @Test
    void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(seriesApp.isAgeValid(2), "Age 2 should be valid");
        assertTrue(seriesApp.isAgeValid(18), "Age 18 should be valid");
        assertTrue(seriesApp.isAgeValid(10), "Age 10 should be valid");
    }

    @Test
    void TestSeriesAgeRestriction_AgeInvalid() {
        assertFalse(seriesApp.isAgeValid(1), "Age 1 should be invalid");
        assertFalse(seriesApp.isAgeValid(19), "Age 19 should be invalid");
        assertFalse(seriesApp.isAgeValid(0), "Age 0 should be invalid");
    }
}

