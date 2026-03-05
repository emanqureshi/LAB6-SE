package com.example.lab5_starter;

import java.io.Serializable;

/**
 * Represents a City with a name and province.
 */
public class City implements Serializable, Comparable<City> {

    private String name;
    private String province;

    /**
     * Empty constructor required for Firestore.
     */
    public City() {
    }

    /**
     * Creates a City object.
     * @param name name of the city
     * @param province province of the city
     */
    public City(String name, String province) {
        this.name = name;
        this.province = province;
    }

    /**
     * Returns the province of the city.
     */
    public String getProvince() {
        return province;
    }

    /**
     * Sets the province of the city.
     */
    public void setProvince(String province) {
        this.province = province;
    }

    /**
     * Returns the name of the city.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the city.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns a string representation of the city.
     */
    @Override
    public String toString() {
        return name + " " + province;
    }

    /**
     * Defines how two City objects are compared for sorting.
     */
    @Override
    public int compareTo(City other) {
        return this.name.compareTo(other.name);
    }

    /**
     * Checks if two City objects are equal.
     */
    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof City)) return false;

        City city = (City) o;

        return getName().equals(city.getName()) &&
                getProvince().equals(city.getProvince());
    }

    /**
     * Generates hash code for City.
     */
    @Override
    public int hashCode() {
        return getName().hashCode() + getProvince().hashCode();
    }
}