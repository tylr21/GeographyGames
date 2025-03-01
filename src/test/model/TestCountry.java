package model;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestCountry {
    
    @Test
    public void testConstructor() {
        Country japan = new Country("Japan", "JP", "Asia", 123753041, 364555);

        assertEquals("Japan", japan.getName());
        assertEquals("JP", japan.getCountryCode());
        assertEquals("Asia", japan.getContinent());
        assertEquals(123753041, japan.getPopulation());
        assertEquals(364555, japan.getSize());
    }

    @Test
    public void testGetPopulation() {

        Country c = new Country("a", "AC", "Asia", 9, 9);

        assertEquals(9, c.getPopulation());

    }

    @Test
    public void testGetSize() {

        Country c = new Country("a", "AC", "Asia", 9, 9);

        assertEquals(9, c.getPopulation());

    }
}
