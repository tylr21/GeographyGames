package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestContinent {
    
    Continent emptyContinent;

    @BeforeEach
    void runBefore() {
        emptyContinent = new Continent("empty");
    }

    @Test
    void testConstructor() {
        // "Africa"
        Continent africa = new Continent("Africa"); // Calling setUpAfrica through constructor
        Continent africa2 = new Continent("empty"); // Empty continent with the setUp method called on it
        africa2.setUpAfrica();

        assertEquals(africa2.getCountries(), africa.getCountries());


        // "Asia"
        Continent asia = new Continent("Asia");
        Continent asia2 = new Continent("empty");
        asia2.setUpAsia();
        
        assertEquals(asia2.getCountries(), asia.getCountries());

        
        // "Europe"
        Continent europe = new Continent("Europe");
        Continent europe2 = new Continent("empty");
        europe2.setUpEurope();
        
        assertEquals(europe2.getCountries(), europe.getCountries());
        
        
        // "North America"
        Continent northAmerica = new Continent("North America");
        Continent northAmerica2 = new Continent("empty");
        northAmerica2.setUpNorthAmerica();
        
        assertEquals(northAmerica2.getCountries(), northAmerica.getCountries());
        
        
        // "Oceania"
        Continent oceania = new Continent("Oceania");
        Continent oceania2 = new Continent("empty");
        oceania2.setUpOceania();
        
        assertEquals(oceania2.getCountries(), oceania.getCountries());


        // "South America"
        Continent southAmerica = new Continent("South America");
        Continent southAmerica2 = new Continent("empty");
        southAmerica2.setUpSouthAmerica();
        
        assertEquals(southAmerica2.getCountries(), southAmerica.getCountries());
    }


    @Test
    void testAddCountry() {
        ArrayList<Country> testList = new ArrayList<Country>();
        Country randomCountry = new Country("test", "TE", "Antarctica", 0, 0);
        
        
        testList.add(randomCountry);
        emptyContinent.addCountry(randomCountry);
        
        assertEquals(testList, emptyContinent.getCountries());
    }

}
