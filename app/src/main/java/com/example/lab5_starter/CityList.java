package com.example.lab5_starter;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Stores and manages a list of cities.
 */
public class CityList {

    /** List storing all cities */
    private ArrayList<City> cities;

    /**
     * Constructor that initializes the city list
     */
    public CityList() {
        cities = new ArrayList<>();
    }

    /**
     * Adds a city to the list if it is not already present.
     *
     * @param city the city to add
     * @throws IllegalArgumentException if the city already exists
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City already exists");
        }

        cities.add(city);
        Collections.sort(cities);
    }

    /**
     * Returns the list of cities.
     *
     * @return the list of cities
     */
    public ArrayList<City> getCities() {
        return cities;
    }

    /**
     * Checks whether the given city exists in the list.
     *
     * @param city the city to search for
     * @return true if the city exists, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes a city from the list.
     *
     * @param city the city to remove
     * @throws IllegalArgumentException if the city does not exist
     */
    public void delete(City city) {
        boolean removed = cities.remove(city);

        if (!removed) {
            throw new IllegalArgumentException("City not found");
        }
    }

    /**
     * Returns the number of cities currently in the list.
     *
     * @return the number of cities
     */
    public int countCities() {
        return cities.size();
    }
}