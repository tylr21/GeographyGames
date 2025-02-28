package model;


import static org.junit.Assert.assertEquals;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import json.JsonFileWriter;

public class TestLoadData {
    
    ArrayList<Country> addedCountries;
    ArrayList<String> removedCountries;

    @Before
    public void setUp() {
        addedCountries = new ArrayList<Country>(); 
        removedCountries = new ArrayList<String>(); 
        Country country1 = new Country("Country1", "C1", "Asia", 1, 1);
        Country country2 = new Country("Country2", "C2", "Africa", 2, 2);
        Country country3 = new Country("Country3", "C3", "Europe", 3, 3);

        addedCountries.add(country1);
        addedCountries.add(country2);
        addedCountries.add(country3);

        removedCountries.add("c1");
        removedCountries.add("c2");
        removedCountries.add("c3");

        new SaveData(addedCountries, removedCountries, "b");
    }

    @Test
    public void testGetAddedCountries() {
        assertEquals(addedCountries, LoadData.getAddedCountries());
    }

    @Test
    public void getRemovedCountries() {
        assertEquals(removedCountries, LoadData.getRemovedCountries());
    }

}
