package model;

import java.util.*;


// Represents a continent with a list of countries in that continent. 
public class Continent {
    private ArrayList<Country> countries;


    /* 
     * REQUIRES: continent is one of: "Africa", "Asia", "Europe", "North America", "Oceania", "South America", "empty"
     * EFFECTS: sets this.countries to the countries in the given continent
     */ 
    public Continent(String continent) {
        this.countries = new ArrayList<Country>();
        if (continent == "Africa") {
            setUpAfrica();
        } else if (continent == "Asia") {
            setUpAsia();
        } else if (continent == "Europe") {
            setUpEurope();
        } else if (continent == "North America") {
            setUpNorthAmerica();
        } else if (continent == "Oceania") {
            setUpOceania();
        } else if (continent == "South America") {
            setUpSouthAmerica();
        }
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
        countries.add(country);
    }

    
    /*
     * EFFECTS: returns this.countries
     */
    public ArrayList<Country> getCountries() {
        return countries;
    }
}
