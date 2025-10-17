package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 * It contains the city's name and the province name.
 */
public class City implements Comparable<City> {

    private String city;
    private String province;

    /**
     * This is the constructor for City.
     *
     * @param city     The name of the city
     * @param province The name of the province
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the name of the city.
     *
     * @return The city name
     */
    public String getCityName() {
        return city;
    }

    /**
     * Gets the name of the province.
     *
     * @return The province name
     */
    public String getProvinceName() {
        return province;
    }

    /**
     * Compares this city to another city by city name.
     *
     * @param other The other city object
     * @return a negative integer, zero, or a positive integer
     *         as this city name is less than, equal to, or greater than the specified city name.
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Checks if this City is equal to another object.
     * Two City objects are considered equal if they have the same city name and province name.
     *
     * @param o The object to compare with this City
     * @return true if both cities have the same name and province, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City city1 = (City) o;
        return city.equals(city1.city) && province.equals(city1.province);
    }

    /**
     * Returns a hash code value for the City object.
     * This is consistent with the equals method.
     *
     * @return hash code based on city and province
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }

    /**
     * Returns a string representation of the City object.
     *
     * @return A string in the format "City, Province"
     */
    @Override
    public String toString() {
        return city + ", " + province;
    }
}
