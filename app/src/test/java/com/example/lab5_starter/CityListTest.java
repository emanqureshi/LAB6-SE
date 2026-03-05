package com.example.lab5_starter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {

    private City mockCity() {
        return new City("Edmonton", "AB");
    }

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    @Test
    void testHasCityTrue() {
        CityList cityList = mockCityList();
        assertTrue(cityList.hasCity(new City("Edmonton", "AB")));
    }

    @Test
    void testHasCityFalse() {
        CityList cityList = mockCityList();
        assertFalse(cityList.hasCity(new City("Toronto", "ON")));
    }

    @Test
    void testDeleteRemovesCity() {
        CityList cityList = mockCityList();
        City c = new City("Edmonton", "AB");

        cityList.delete(c);

        assertFalse(cityList.hasCity(c));
        assertEquals(0, cityList.countCities());
    }

    @Test
    void testDeleteThrowsWhenMissing() {
        CityList cityList = mockCityList();

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(new City("Karachi", "SD"));
        });
    }

    @Test
    void testCountCities() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities());

        cityList.add(new City("Edmonton", "AB"));
        cityList.add(new City("Toronto", "ON"));

        assertEquals(2, cityList.countCities());
    }
}