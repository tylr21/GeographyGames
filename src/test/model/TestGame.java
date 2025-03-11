package model;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

public class TestGame {
    
    Game game;
    ArrayList<Country> countryList;
    Country c1;
    Country c2;
    Country c3;
    Country c4;

    @Before
    public void setUp() {

        countryList = new ArrayList<Country>();
        c1 = new Country("Country1", "C1", "Asia", 100, 100);
        c2 = new Country("Country2", "C2", "Africa", 200, 200);
        c3 = new Country("Country3", "C3", "Europe", 3, 3);
        c4 = new Country("Country4", "C4", "Europe", 400, 400);

        countryList = new ArrayList<Country>();
        countryList.add(c1);
        countryList.add(c2);
        countryList.add(c3);
        countryList.add(c4);

        game = new GuessCountry(countryList);
    }

    @Test
    public void testGetEndScreen() {
        String expected = 
                  " __________________________________\n"
                + "|                                  |\n"
                + "|            GAME OVER             |\n"
                + "|         ---------------          |\n"
                + "|                                  |\n"
                + "|" + game.centerPad("Countries Guessed: " + 0 + " / " + 4, 34) + "|\n"
                + "|                                  |\n"
                + "|" + game.centerPad("Skips: " + Integer.toString(0), 34) + "|\n"
                + "|                                  |\n"
                + "|" + game.centerPad("Mistakes: " + Integer.toString(0), 34) + "|\n"
                + "|                                  |\n"
                + "|__________________________________|";

        assertEquals(expected, game.getEndScreen());
    }

    @Test
    public void testManageGuess() {

        assertEquals("\nIncorrect. Try again.", game.manageGuess("wrong guess"));

    }



    @Test
    public void testCenterPad() {
        assertEquals("   Test   ", game.centerPad("Test", 10));
        assertEquals("Test", game.centerPad("Test", 1));
    }

    @Test
    public void testAddCommas() {
        assertEquals("1,000", game.addCommas(1000));
        assertEquals("100", game.addCommas(100));
    }
}
