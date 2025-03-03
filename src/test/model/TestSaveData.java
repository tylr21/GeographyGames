package model;


import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import persistence.JsonFileReader;
import persistence.SaveData;

public class TestSaveData {
    
    ArrayList<Country> addedCountries;
    ArrayList<String> removedCountries;
    SaveData sd;

    @Before
    public void setUp() throws IOException {
        addedCountries = new ArrayList<>();
        removedCountries = new ArrayList<>();
        sd = new SaveData(addedCountries, removedCountries, "b");
    }

    @Test
    public void testConstructor() throws IOException {

        addedCountries.add(new Country("Country1", "C1", "Asia", 1, 1));
        removedCountries.add("C1");

        sd = new SaveData(addedCountries, removedCountries, "b");

        ArrayList<Country> countriesFromJsonFile = JsonFileReader.getCountriesFromFile("data\\addedCountries.json");

        
        for (int i = 0; i < countriesFromJsonFile.size(); i++) {
            
            Country c1 = addedCountries.get(i);
            Country c2 = countriesFromJsonFile.get(i);

            assertEquals(c1.getName(), c2.getName());
            assertEquals(c1.getCountryCode(), c2.getCountryCode());
            assertEquals(c1.getContinent(), c2.getContinent());
            assertEquals(c1.getPopulation(), c2.getPopulation());
            assertEquals(c1.getSize(), c2.getSize());
        }

        assertEquals(removedCountries, JsonFileReader.getStringsFromFile("data\\removedCountries.json"));
    }

    @Test
    public void testSaveOptionsString() {

        String expectedString = 
                  " __________________________________\n"
                + "|            SAVE MENU             |\n"
                + "|           ___________            |\n"
                + "|                                  |\n"
                + "|    'A' - Save added countries    |\n"
                + "|    'R' - Save removed countries  |\n"
                + "|    'B' - Save both               |\n"
                + "|__________________________________|";
        
        assertEquals(expectedString, SaveData.saveOptionsString());
    }

    @Test
    public void testManageChoice() throws IOException {
        assertEquals(0, JsonFileReader.getCountriesFromFile("data\\addedCountries.json").size());
        assertEquals(0, JsonFileReader.getStringsFromFile("data\\removedCountries.json").size());

        addedCountries.add(new Country("Country1", "C1", "Asia", 1, 1));
        addedCountries.add(new Country("Country2", "C2", "Africa", 2, 2));
        removedCountries.add("C1");
        removedCountries.add("C2");


        // Saves added countries
        sd = new SaveData(addedCountries, removedCountries, "a");

        ArrayList<Country> countriesFromJsonFile = JsonFileReader.getCountriesFromFile("data\\addedCountries.json");

        
        for (int i = 0; i < countriesFromJsonFile.size(); i++) {
            
            Country c1 = addedCountries.get(i);
            Country c2 = countriesFromJsonFile.get(i);

            assertEquals(c1.getName(), c2.getName());
            assertEquals(c1.getCountryCode(), c2.getCountryCode());
            assertEquals(c1.getContinent(), c2.getContinent());
            assertEquals(c1.getPopulation(), c2.getPopulation());
            assertEquals(c1.getSize(), c2.getSize());
        }


        // Saves removed countries
        sd = new SaveData(addedCountries, removedCountries, "r");
        ArrayList<String> removedStringsFromJson = JsonFileReader.getStringsFromFile("data\\removedCountries.json");

        for (int i = 0; i < removedStringsFromJson.size(); i++) {
            assertEquals(removedCountries.get(i), removedStringsFromJson.get(i));
        }


        // Saves both
        addedCountries.add(new Country("Country3", "C3", "South America", 3, 3));
        removedCountries.add("C3");

        sd = new SaveData(addedCountries, removedCountries, "b");

        countriesFromJsonFile = JsonFileReader.getCountriesFromFile("data\\addedCountries.json");
        removedStringsFromJson = JsonFileReader.getStringsFromFile("data\\removedCountries.json");

        for (int i = 0; i < countriesFromJsonFile.size(); i++) {
            
            Country c1 = addedCountries.get(i);
            Country c2 = countriesFromJsonFile.get(i);

            assertEquals(c1.getName(), c2.getName());
            assertEquals(c1.getCountryCode(), c2.getCountryCode());
            assertEquals(c1.getContinent(), c2.getContinent());
            assertEquals(c1.getPopulation(), c2.getPopulation());
            assertEquals(c1.getSize(), c2.getSize());
        }

        for (int i = 0; i < removedStringsFromJson.size(); i++) {
            assertEquals(removedCountries.get(i), removedStringsFromJson.get(i));
        }
    }


    @Test
    public void testSaveAdded() throws IOException {
        addedCountries.add(new Country("Country1", "C1", "Asia", 1, 1));
        addedCountries.add(new Country("Country2", "C2", "Africa", 2, 2));

        sd = new SaveData(addedCountries, removedCountries, "r"); // Saves removes as to not alter addedCountries.json

        sd.saveAdded();

        ArrayList<Country> countriesFromJsonFile = JsonFileReader.getCountriesFromFile("data\\addedCountries.json");

        
        for (int i = 0; i < countriesFromJsonFile.size(); i++) {
            
            Country c1 = addedCountries.get(i);
            Country c2 = countriesFromJsonFile.get(i);

            assertEquals(c1.getName(), c2.getName());
            assertEquals(c1.getCountryCode(), c2.getCountryCode());
            assertEquals(c1.getContinent(), c2.getContinent());
            assertEquals(c1.getPopulation(), c2.getPopulation());
            assertEquals(c1.getSize(), c2.getSize());
        }
    }


    @Test
    public void testSaveRemoved() throws IOException {
        removedCountries.add("C1");
        removedCountries.add("C2");

        sd = new SaveData(addedCountries, removedCountries, "a"); // Saves added as to not alter removedCountries.json

        sd.saveRemoved();

        ArrayList<String> removedStringsFromJson = JsonFileReader.getStringsFromFile("data\\removedCountries.json");

        for (int i = 0; i < removedStringsFromJson.size(); i++) {
            assertEquals(removedCountries.get(i), removedStringsFromJson.get(i));
        }
    }
}
