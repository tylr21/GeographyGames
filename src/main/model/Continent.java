package model;

import java.util.*;

import persistence.JsonFileReader;


// Represents a continent with a list of countries in that continent. 
public class Continent {
    private ArrayList<Country> countries;


    /* 
     * REQUIRES: continent is one of: "Africa", "Asia", "Europe", "North America", "Oceania", "South America", "empty"
     * EFFECTS: sets this.countries to the countries in the given continent
     */ 
    public Continent(String continent) {
        this.countries = new ArrayList<Country>();
        setCountries(continent);
    }

    /*
     * EFFECTS: returns this.countries
     */
    public ArrayList<Country> getCountries() {
        return countries;
    }

    
    /*
     * MODIFIES: this
     * EFFECTS: adds the given country to this.countries
     */
    public void addCountry(Country country) {
        countries.add(country);
    }

    public void removeCountry(Country country) {
        countries.remove(country);
    }


    // REQUIRES: continent is one of the 6 continents with countries
    // MODIFIES: this
    // EFFECTS: Given a continent, adds all of the countries in that continent to this.countries
    public void setCountries(String continent) {
                
        String filePath = "data\\defaultCountries.json";
        
        ArrayList<Country> allCountries = JsonFileReader.getCountriesFromFile(filePath);

        for (Country c : allCountries) {
            if (c.getContinent().equals(continent)) {

                countries.add(c);
            }
        }
    }
}
