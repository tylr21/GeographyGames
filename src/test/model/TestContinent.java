package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class TestContinent {
    
    @Test
    void testConstructor() {
       
        Continent southAmerica = new Continent("South America");

        ArrayList<Country> southAmericaList = new ArrayList<Country>();
        southAmericaList.add(new Country("Argentina", "AR", "South America", 45696159, 2736690));
        southAmericaList.add(new Country("Bolivia", "BO", "South America", 12413315, 1083300));
        southAmericaList.add(new Country("Brazil", "BR", "South America", 211998573, 8358140));
        southAmericaList.add(new Country("Chile", "CL", "South America", 19764771, 743532));
        southAmericaList.add(new Country("Colombia", "CO", "South America", 52886363, 1109500));
        southAmericaList.add(new Country("Ecuador", "EC", "South America", 18135478, 248360));
        southAmericaList.add(new Country("Guyana", "GY", "South America", 831087, 196850));
        southAmericaList.add(new Country("Paraguay", "PY", "South America", 6929153, 397300));
        southAmericaList.add(new Country("Peru", "PE", "South America", 34217848, 1280000));
        southAmericaList.add(new Country("Suriname", "SR", "South America", 634431, 156000));
        southAmericaList.add(new Country("Uruguay", "UY", "South America", 3386588, 175020));
        southAmericaList.add(new Country("Venezuela", "VE", "South America", 28405543, 882050));

        for (int i = 0; i < southAmericaList.size(); i++) {

            Country c1 = southAmerica.getCountries().get(i);
            Country c2 = southAmericaList.get(i);


            if (!(c1.getName().equals(c2.getName()) && 
                  c1.getCountryCode().equals(c2.getCountryCode()) &&
                  c1.getContinent().equals(c2.getContinent())) &&
                  c1.getPopulation() == c2.getPopulation() && 
                  c1.getSize() == c2.getSize()) {
                fail();
            }
        }
    }


    @Test
    void testAddCountry() {
        Continent emptyContinent = new Continent("empty");

        ArrayList<Country> testList = new ArrayList<Country>();
        Country randomCountry = new Country("test", "TE", "Antarctica", 0, 0);
        
        
        testList.add(randomCountry);
        emptyContinent.addCountry(randomCountry);
        
        assertEquals(testList, emptyContinent.getCountries());
    }

    @Test
    void testRemoveCountry() {
        Continent emptyContinent = new Continent("empty");

        ArrayList<Country> testList = new ArrayList<Country>();

        Country randomCountry = new Country("test", "TE", "Antarctica", 0, 0);
        
        emptyContinent.addCountry(randomCountry);
        emptyContinent.removeCountry(randomCountry);
        assertEquals(testList, emptyContinent.getCountries());

    }

}
