package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

public class TestGuessCountry {
    
    GuessCountry game;
    ArrayList<Country> countryList;
    Country c1;
    Country c2;
    Country c3;


    @Before
    public void setUp() {
        c1 = new Country("Country1", "C1", "Asia", 100, 100);
        c2 = new Country("Country2", "C2", "Africa", 200, 200);
        c3 = new Country("Country3", "C3", "Europe", 300, 300);

        countryList = new ArrayList<Country>();
        countryList.add(c1);
        countryList.add(c2);
        countryList.add(c3);

        game = new GuessCountry(countryList);
    }

    @Test
    public void testConstructor() {
        assertEquals(countryList, game.getCountryList());
        assertEquals(0, game.getScore());
        assertEquals(0, game.getMistakes());
        assertEquals(0, game.getSkips());
        assertEquals(3, game.getTotalCountries());
        assertEquals(0, game.getCurrentIndex());
        assertEquals(c1, game.getCurrentCountry());
    }

    @Test
    public void testGetIntroduceGameString() {
        String expectedString = 
                  " ___________________________________________________________________________\n"
                + "|                            Guess Country                                  |\n"
                + "|                          _________________                                |\n"
                + "|                                                                           |\n"
                + "|  RULES:                                                                   |\n"
                + "|     - You will be given a countries continent, landmass (km^2), and       |\n"
                + "|       population                                                          |\n"
                + "|     - Guess which country it is by typing its name/country code           |\n"
                + "|                                                                           |\n"
                + "|                         ___________________                               |\n"
                + "|  CONTROLS:                                                                |\n"
                + "|     - S: Skip country                                                     |\n"
                + "|     - Q: Quit game                                                        |\n"
                + "|     - E: Exit program                                                     |\n"
                + "|                                                                           |\n"
                + "_____________________________________________________________________________";
        assertEquals(expectedString, game.getIntroduceGameString());
    }

    @Test
    public void testGetEndScreen() {
        String expectedString = 
                " __________________________________\n"
                + "|                                  |\n"
                + "|            GAME OVER             |\n"
                + "|         ---------------          |\n"
                + "|                                  |\n"
                + "|" + centerPad("Countries Guessed: " + 0 + " / " + 3, 34) + "|\n"
                + "|                                  |\n"
                + "|" + centerPad("Skips: " + 0, 34) + "|\n"
                + "|                                  |\n"
                + "|" + centerPad("Mistakes: " + 0, 34) + "|\n"
                + "|                                  |\n"
                + "|__________________________________|";;

        assertEquals(expectedString, game.getEndScreen());
    }


    @Test
    public void testGetCountryStats() {
        String expectedString = "Continent: " + "Asia" + "\nPopulation: " + "100" + "\nSize: " + "100";
        assertEquals(expectedString, game.getCountryStats());
    }


    @Test
    public void testNextCountry() {
        game.nextCountry();
        assertEquals(1, game.getCurrentIndex());
        assertEquals(c2, game.getCurrentCountry());

        game.nextCountry();
        assertEquals(2, game.getCurrentIndex());
        assertEquals(c3, game.getCurrentCountry());

        game.nextCountry();
        assertEquals(3, game.getCurrentIndex());
        assertEquals(null, game.getCurrentCountry());
    }


    @Test
    public void testManageGuess() {

        assertEquals("\nIncorrect. Try again.", game.manageGuess("Czechia"));
        assertEquals(c1, game.getCurrentCountry());
        assertEquals(1, game.getMistakes());

        assertEquals("\nThat country was " + c1.getName() + ".", game.manageGuess("s"));
        assertEquals(c2, game.getCurrentCountry());
        assertEquals(1, game.getSkips());

        assertEquals("\nCorrect! Current score: " + "1" + ".", game.manageGuess("country2"));
        assertEquals("\nCorrect! Current score: " + "2" + ".", game.manageGuess("c3"));
        
        assertEquals(2, game.getScore());
        assertEquals(1, game.getMistakes());
        assertEquals(1, game.getSkips());
    }

    @Test
    public void testGameOver() {
        assertFalse(game.gameOver());
        game.nextCountry();
        game.nextCountry();
        game.nextCountry();
        assertTrue(game.gameOver());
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
