package model;

import java.util.*;


// Represents a continent with a list of countries in that continent. 
public class Continent {
    private ArrayList<Country> countries;


    /* 
     * REQUIRES: continent is one of: "North America", "South America", "Europe", "Africa", "Asia", "Oceania", "empty"
     * EFFECTS: sets this.countries to the countries in the given continent
     */ 
    public Continent(String continent) {
    }


    /* The following 6 methods do the same task but with different countries, so their specifications are all the same:
     * 
     * MODIFIES: this
     * EFFECTS: Adds the countries in the given continent to this.countries
     * 
     */
    public void setUpAfrica() {
    }

    public void setUpAsia() {
    }

    public void setUpEurope() {
    }

    public void setUpNorthAmerica() {
    }

    public void setUpOceania() {
    }

    public void setUpSouthAmerica() {
    }


    /*
     * MODIFIES: this
     * EFFECTS: adds the given country to this.countries
     */
    public void addCountry(Country country) {
    }

    
    /*
     * EFFECTS: returns this.countries
     */
    public ArrayList<Country> getCountries() {
        return countries;
    }
}
