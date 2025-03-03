package model;

import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.Test;

import persistence.JsonFileReader;
import persistence.JsonFileWriter;

public class TestJsonFileWriter {
    
    @Test
    public void writeCountryListToFile() throws IOException {

        JsonFileWriter jfw = new JsonFileWriter();
        Country c1 = new Country("Country1", "C1", "Asia", 100, 100);
        Country c2 = new Country("Country2", "C2", "Africa", 200, 200);
        Country c3 = new Country("Country3", "C3", "Europe", 3, 3);
        Country c4 = new Country("Country4", "C4", "Europe", 400, 400);

        ArrayList<Country> countryList = new ArrayList<Country>();
        countryList.add(c1);
        countryList.add(c2);
        countryList.add(c3);
        countryList.add(c4);

        JsonFileWriter.writeCountryListToFile("data\\addedCountries.json", countryList);

        ArrayList<Country> countriesFromFile = JsonFileReader.getCountriesFromFile("data\\addedCountries.json");

        for (int i = 0; i < countryList.size(); i++) {
            Country country1 = countryList.get(i);
            Country country2 = countriesFromFile.get(i);

            assertEquals(country1.getName(), country2.getName());
            assertEquals(country1.getCountryCode(), country2.getCountryCode());
            assertEquals(country1.getContinent(), country2.getContinent());
            assertEquals(country1.getPopulation(), country2.getPopulation());
            assertEquals(country1.getSize(), country2.getSize());
        }
    }

    @Test
    public void writeStringListToFile() throws IOException {
        ArrayList<String> stringList = new ArrayList<String>();

        stringList.add("a");
        stringList.add("b");
        stringList.add("c");

        JsonFileWriter.writeStringListToFile("data\\removedCountries.json", stringList);

        ArrayList<String> stringsFromFile = JsonFileReader.getStringsFromFile("data\\removedCountries.json");

        assertEquals(stringList, stringsFromFile);
    }



}
