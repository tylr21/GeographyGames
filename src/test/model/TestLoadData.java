package model;


import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import persistence.LoadData;
import persistence.SaveData;

public class TestLoadData {
    
    ArrayList<Country> addedCountries;
    ArrayList<String> removedCountries;

    ArrayList<Country> africa;
    ArrayList<Country> asia;
    ArrayList<Country> europe;
    ArrayList<Country> northAmerica;
    ArrayList<Country> oceania;
    ArrayList<Country> southAmerica;

    @Before
    public void setUp() throws IOException {
        addedCountries = new ArrayList<Country>(); 
        removedCountries = new ArrayList<String>(); 
        Country country1 = new Country("Country1", "C1", "Africa", 1, 1);
        Country country2 = new Country("Country2", "C2", "Asia", 2, 2);
        Country country3 = new Country("Country3", "C3", "Europe", 3, 3);
        Country country4 = new Country("Country4", "C4", "North America", 4, 4);
        Country country5 = new Country("Country5", "C5", "Oceania", 5, 5);
        Country country6 = new Country("Country6", "C6", "South America", 6, 6);

        addedCountries.add(country1);
        addedCountries.add(country2);
        addedCountries.add(country3);
        addedCountries.add(country4);
        addedCountries.add(country5);
        addedCountries.add(country6);

        removedCountries.add("Country1");
        removedCountries.add("Country2");
        removedCountries.add("Country3");
        removedCountries.add("Country4");
        removedCountries.add("Country5");
        removedCountries.add("Country6");

        new SaveData(addedCountries, removedCountries, "b"); // Saves the 6 countries to addedCountries

        africa = new ArrayList<Country>();
        asia = new ArrayList<Country>();
        europe = new ArrayList<Country>();
        northAmerica = new ArrayList<Country>();
        oceania = new ArrayList<Country>();
        southAmerica = new ArrayList<Country>();


        Country c1 = new Country("1", "C.1", "Africa", 1, 1);
        Country c2 = new Country("2", "C.2", "Asia", 2, 2);
        Country c3 = new Country("3", "C.3", "Europe", 3, 3);
        Country c4 = new Country("4", "C.4", "North America", 4, 4);
        Country c5 = new Country("5", "C.5", "Oceania", 5, 5);
        Country c6 = new Country("6", "C.6", "South America", 6, 6);
        Country c7 = new Country("7", "C.7", "South America", 7, 7);

        // Gives each continent 1 country
        africa.add(c1);
        asia.add(c2);
        europe.add(c3);
        northAmerica.add(c4);
        oceania.add(c5);
        southAmerica.add(c6);
        southAmerica.add(c7);
    }


    @Test
    public void testConstructor() {
        new LoadData(africa, asia, europe, northAmerica, oceania, southAmerica, "b");
        
        assertEquals(1, africa.size());
        assertEquals(1, asia.size());
        assertEquals(1, europe.size());
        assertEquals(1, northAmerica.size());
        assertEquals(1, oceania.size());
        assertEquals(2, southAmerica.size());
    }

    @Test
    public void testGetAddedCountries() {

        ArrayList<Country> countryListFromMethod = LoadData.getAddedCountries();

        int i = 0;
        for (Country c1 : addedCountries) {
            Country c2 = countryListFromMethod.get(i);

            assertEquals(c1.getName(), c2.getName());
            assertEquals(c1.getCountryCode(), c2.getCountryCode());
            assertEquals(c1.getContinent(), c2.getContinent());
            assertEquals(c1.getPopulation(), c2.getPopulation());
            assertEquals(c1.getSize(), c2.getSize());

            i++;
        }
    }

    @Test
    public void testGetRemovedCountries() {
        assertEquals(removedCountries, LoadData.getRemovedCountries());
    }

    @Test 
    public void testLoadOptionsString() {
        String expectedString = 
                  " __________________________________\n"
                + "|            LOAD MENU             |\n"
                + "|           ___________            |\n"
                + "|                                  |\n"
                + "|    'A' - Load added countries    |\n"
                + "|    'R' - Load removed countries  |\n"
                + "|    'B' - Load both               |\n"
                + "|__________________________________|";;
        
        assertEquals(expectedString, LoadData.loadOptionsString());
    }

    @Test
    public void testManageChoice() {

        new LoadData(africa, asia, europe, northAmerica, oceania, southAmerica, "a"); // Calls manageChoice with option a

        assertEquals(2, africa.size());
        assertEquals(2, asia.size());
        assertEquals(2, europe.size());
        assertEquals(2, northAmerica.size());
        assertEquals(2, oceania.size());
        assertEquals(3, southAmerica.size());

        new LoadData(africa, asia, europe, northAmerica, oceania, southAmerica, "r"); // Calls manageChoice with option r

        assertEquals(1, africa.size());
        assertEquals(1, asia.size());
        assertEquals(1, europe.size());
        assertEquals(1, northAmerica.size());
        assertEquals(1, oceania.size());
        assertEquals(2, southAmerica.size());
    }

    @Test
    public void testIncorrectName() throws IOException {
        removedCountries.add("AKHKLJBLBCEW");

        new SaveData(addedCountries, removedCountries, "r");
        new LoadData(africa, asia, europe, northAmerica, oceania, southAmerica, "r");

        assertEquals(1, africa.size());
    }
}
