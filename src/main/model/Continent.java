package model;

import java.io.*;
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
        String filePath = "src\\main\\model\\CountryList.csv";
        String l = "";
        Country c;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));

            while ((l = reader.readLine()) != null) {
                String[] countryFields = l.split(",");
                
                if (countryFields[2].equals(continent)) {
                    c = new Country(countryFields[0], countryFields[1], countryFields[2], 
                    Integer.parseInt(countryFields[3]), Integer.parseInt(countryFields[4]));


                    this.countries.add(c);
                }    
            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}
