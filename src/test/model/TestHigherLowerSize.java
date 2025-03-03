package model;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

public class TestHigherLowerSize {
    HigherLowerSize game;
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

        game = new HigherLowerSize(countryList);
    }

    @Test
    public void testConstructor() {
        assertEquals(countryList, game.getCountryList());
        assertEquals(0, game.getScore());
        assertEquals(4, game.getTotalCountries());
        assertFalse(game.getGameOver());
        assertFalse(game.getGameWon());
        assertEquals(0, game.getCurrentIndex());
        assertEquals(c1, game.getPreviousCountry());
        assertEquals(c2, game.getCurrentCountry());
    }

    @Test
    public void testGetIntroduceGameString() {
        String expected = 
              " ___________________________________________________________________________\n"
            + "|                         Higher/Lower - Size                               |\n"
            + "|                          _________________                                |\n"
            + "|                                                                           |\n"
            + "|  RULES:                                                                   |\n"
            + "|     - 2 countries will be provided. One will have the size (km^2) shown.  |\n"
            + "|       You will guess whether the 2nd country has Higher (H) or            |\n"
            + "|       Lower (L) size than the given country.                              |\n"
            + "|     - If you are correct, your score is incremented by 1                  |\n"
            + "|     - If you are incorrect, the game ends                                 |\n"
            + "|                                                                           |\n"
            + "|                         ___________________                               |\n"
            + "|  CONTROLS:                                                                |\n"
            + "|     - H: Higher                                                           |\n"
            + "|     - L: Lower                                                            |\n"
            + "|                                                                           |\n"
            + "|     - Q: Quit game                                                        |\n"
            + "|     - E: Exit program                                                     |\n"
            + "|                                                                           |\n"
            + "_____________________________________________________________________________";

        assertEquals(expected, game.getIntroduceGameString());
    }

    @Test
    public void testGetEndScreen() {

        String expected = 
                  " __________________________________\n"
                + "|                                  |\n"
                + "|            GAME OVER             |\n"
                + "|         ---------------          |\n"
                + "|                                  |\n"
                + "|" + centerPad("Final Score:  " + 0 + " / " + 3, 34) + "|\n"
                + "|                                  |\n"
                + "|                                  |\n"
                + "|__________________________________|";
        
        assertEquals(expected, game.getEndScreen());
    }

    @Test
    public void testGameWonString() {
        String expected = "-----------------------------------------\nCorrectly guessed all countries, you win!\n" 
        + "-----------------------------------------\n" + game.getEndScreen(); 

        assertEquals(expected, game.gameWonString());
    }


    @Test
    public void testManageUserGuessHigher() {

        assertEquals("Invalid command, please try again.", game.manageUserGuess("wlabclawcejubwal")); // Invalid command
        assertEquals("Correct! Country2 has a size of: 200\nScore: 1.", game.manageUserGuess("h")); // Correct country
        assertEquals("Incorrect. Game over.", game.manageUserGuess("h")); // Incorrect

        assertEquals(1, game.getScore());
        assertTrue(game.getGameOver());
        assertFalse(game.getGameWon());
        assertEquals(1, game.getCurrentIndex());
    }

    @Test
    public void testManageUserGuessLower() {

        assertEquals("Invalid command, please try again.", game.manageUserGuess("wlabclawcejubwal")); // Invalid command
        assertEquals("Correct! Country2 has a size of: 200\nScore: 1.", game.manageUserGuess("h")); // Correct country
        assertEquals("Correct! Country3 has a size of: 3\nScore: 2.", game.manageUserGuess("L")); // Correct
        assertEquals("Incorrect. Game over.", game.manageUserGuess("l"));

        assertEquals(2, game.getScore());
        assertTrue(game.getGameOver());
        assertFalse(game.getGameWon());
        assertEquals(2, game.getCurrentIndex());
    }


    @Test
    public void testNextCountries() {
        game.nextCountries();
        assertEquals(1, game.getCurrentIndex());
        assertEquals(c2, game.getPreviousCountry());
        assertEquals(c3, game.getCurrentCountry());

        game.nextCountries();
        assertEquals(2, game.getCurrentIndex());
        assertEquals(c3, game.getPreviousCountry());
        assertEquals(c4, game.getCurrentCountry());

        game.nextCountries();
        assertEquals(3, game.getCurrentIndex());
        assertNull(game.getCurrentCountry());
        assertTrue(game.getGameOver());
        assertTrue(game.getGameWon());
    }

    @Test
    public void testGetCurrentStats() {
        String expected = "----------------------------\nGiven: " + c1.getName() + " - " 
        + 100 + "\nGuess: " + c2.getName();

        assertEquals(expected, game.getCurrentStats());
    }
    
    public String centerPad(String s, int totalSpace) {
        int padding =  totalSpace - s.length();
        String padChar = " ";
    
            
        if (padding <= 0) {
            return s;
        } else {
            if (padding % 2 == 0) {
                return padChar.repeat(padding / 2) + s + padChar.repeat(padding / 2);
            } else {
                return padChar.repeat(padding / 2) + s + padChar.repeat(padding / 2 + 1);
            }
        }
    }
}
