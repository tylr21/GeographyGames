package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

public class TestTypeCountries {
    
    TypeCountries game;
    ArrayList<Country> countryList;
    Country c1;
    Country c2;
    Country c3;
    Country c4;

    @Before
    public void setUp() {
        c1 = new Country("Country1", "C1", "Asia", 100, 100);
        c2 = new Country("Country2", "C2", "Africa", 200, 200);
        c3 = new Country("Country3", "C3", "Europe", 3, 3);
        c4 = new Country("Country4", "C4", "Europe", 400, 400);

        countryList = new ArrayList<Country>();
        countryList.add(c1);
        countryList.add(c2);
        countryList.add(c3);
        countryList.add(c4);

        game = new TypeCountries(countryList);
    }

    @Test
    public void testConstructor() {
        assertEquals(countryList, game.getCountryList());
        assertEquals(4, game.getTotalCountries());
        assertEquals(0, game.getScore());
    }

    @Test
    public void testGetIntroduceGameString() {
        String expected = " ___________________________________________________________________________\n"
                        + "|                            Type Countries                                 |\n"
                        + "|                          _________________                                |\n"
                        + "|                                                                           |\n"
                        + "|  RULES:                                                                   |\n"
                        + "|     - From the continents you provided, type as many of the country name  |\n"
                        + "|       or country codes that you know                                      |\n"
                        + "|     - The game ends when you give up or type the name of every country    |\n"
                        + "|       in the continents you provided                                      |\n"
                        + "|                                                                           |\n"
                        + "|                         ___________________                               |\n"
                        + "|  CONTROLS:                                                                |\n"
                        + "|     - Q: Quit game                                                        |\n"
                        + "|     - E: Exit program                                                     |\n"
                        + "|___________________________________________________________________________|\n"
                        + "Begin typing!";
        
        assertEquals(expected, game.getIntroduceGameString());
    }

    @Test
    public void testGetEndScreen() {
        String expected = "\nYou missed the following " + 4 + " countries:" 
        + "\n1. Country1" + "\n2. Country2" + "\n3. Country3" + "\n4. Country4"
        + "\n ____________________________\n| Final Score: " + 0 + " out of " + 4 + ".  |\n"
        + " ----------------------------";

        assertEquals(expected, game.getEndScreen());
    }

    @Test
    public void testManageGuess() {

        assertEquals("Not a valid country, please try again.\n", game.manageGuess("jlbajksbclkajwbe")); // Invalid guess
        assertEquals(0, game.getScore());
        assertEquals(4, game.getCountryList().size());

        assertEquals("Score: 1 / 4.\n", game.manageGuess("Country2"));
        assertEquals(1, game.getScore());
        assertEquals(3, game.getCountryList().size());
    }

    @Test
    public void testGetIndexOfCountry() {

        assertEquals(-1, game.getIndexOfCountry("invalid country"));
        assertEquals(0, game.getIndexOfCountry("country1"));
        assertEquals(1, game.getIndexOfCountry("country2"));
        assertEquals(2, game.getIndexOfCountry("Country3"));
        assertEquals(3, game.getIndexOfCountry("Country4"));

        game.manageGuess("Country2");

        assertEquals(0, game.getIndexOfCountry("C1"));
        assertEquals(-1, game.getIndexOfCountry("country2"));
        assertEquals(1, game.getIndexOfCountry("C3"));
        assertEquals(2, game.getIndexOfCountry("C4"));
    }

    @Test
    public void testGameOver() {
        game.manageGuess("C1");
        game.manageGuess("Country2");
        game.manageGuess("c3");
        assertFalse(game.gameOver());
        
        game.manageGuess("country4");
        assertTrue(game.gameOver());
    }
}
