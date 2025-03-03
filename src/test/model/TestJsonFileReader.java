package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.io.IOException;
import java.util.ArrayList;


import org.junit.Test;

import persistence.JsonFileReader;
import persistence.SaveData;

public class TestJsonFileReader {

    @Test
    public void testGetCountriesFromFile() throws IOException {


        JsonFileReader jfr = new JsonFileReader();

        ArrayList<Country> countries = new ArrayList<Country>();

        Country country1 = new Country("C1", "C1", "Asia", 9, 9);
        Country country2 = new Country("C2", "C2", "Africa", 9, 9);

        countries.add(country1);
        countries.add(country2);

        new SaveData(countries, null, "a");

        ArrayList<Country> countriesFromFile = JsonFileReader.getCountriesFromFile("data\\addedCountries.json");
        for (int i = 0; i < countries.size(); i++) {
            Country c1 = countries.get(i);
            Country c2 = countriesFromFile.get(i);

            assertEquals(c1.getName(), c2.getName());
            assertEquals(c1.getCountryCode(), c2.getCountryCode());
            assertEquals(c1.getContinent(), c2.getContinent());
            assertEquals(c1.getPopulation(), c2.getPopulation());
            assertEquals(c1.getSize(), c2.getSize());
        }



    }

    @Test
    public void testGetStringsFromFile() throws IOException {
        ArrayList<String> strings = new ArrayList<String>();

        strings.add("a");
        strings.add("b");
        strings.add("c");

        new SaveData(null, strings, "r");

        ArrayList<String> stringsFromFile = JsonFileReader.getStringsFromFile("data\\removedCountries.json");

        assertEquals(strings, stringsFromFile);
    }


    @Test
    public void testWrongFilePath() {
        try {
            JsonFileReader.getCountriesFromFile("Wrong path");
            fail();
        } catch (Exception e) {
        }

        try {
            JsonFileReader.getStringsFromFile("Wrong path");
            fail();
        } catch (Exception e) {
        }
    }


}
