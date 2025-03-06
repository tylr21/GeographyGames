package model;

import static org.junit.Assert.*;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

public class TestMainApp {
    
    MainApp app;


    @Before
    public void setUp() {
        app = new MainApp();
    }

    public Boolean listsAreEqual(ArrayList<Country> expected, ArrayList<Country> actual) {
        for (Country c : actual) {
            String foundCountryName = null;

            for (Country c2 : expected) {
                if (c.getName().equals(c2.getName())) {
                    foundCountryName = c2.getName();
                }
            }

            if (foundCountryName == null) {
                return false;
            }
        }

        return true;
    }


    @Test
    public void testConstructor() {
        assertEquals(55, app.getAfrica().getCountries().size());
        assertEquals(47, app.getAsia().getCountries().size());
        assertEquals(46, app.getEurope().getCountries().size());
        assertEquals(24, app.getNorthAmerica().getCountries().size());
        assertEquals(14, app.getOceania().getCountries().size());
        assertEquals(12, app.getSouthAmerica().getCountries().size());

        assertEquals(new ArrayList<Country>(), app.getAddedCountries());
        assertEquals(new ArrayList<String>(), app.getRemovedCountries());
    }

    @Test
    public void testPickContinents() {

        ArrayList<String> expected = new ArrayList<String>();
        expected.add("All");

        assertEquals(expected, app.pickContinents("0"));
        assertEquals(expected, app.pickContinents("0123"));

        expected.remove(0);
        expected.add("Africa");
        assertEquals(expected, app.pickContinents("4"));

        expected.add("Asia");
        assertEquals(expected, app.pickContinents("45"));

        expected.add("North America");
        expected.add("South America");
        assertEquals(expected, app.pickContinents("4512"));

        expected.add("Oceania");
        expected.add("Europe");
        assertEquals(expected, app.pickContinents("451263"));
        assertEquals(expected, app.pickContinents("451278963"));
        assertEquals(expected, app.pickContinents("445511226633"));
    }

    
    @Test
    public void testGetViewCountriesString() {

        ArrayList<Country> allCountries = app.getAllCountries();
        
        StringBuilder expected = new StringBuilder();
        String separator = "-";

        expected.append("|    "
                + app.centerPad("Name", 29) + "|"
                + app.centerPad("Continent", 20) + "|"
                + app.centerPad("Country Code", 20) + "|"
                + app.centerPad("Population", 20) + "|"
                + app.centerPad("Size", 20) + "|\n" 
                + separator.repeat(119) + "\n");
    

        String countriesString = "";
        int i = 1;
        for (Country country : allCountries) {
            String numString = i + ".";
            countriesString +=
                    app.centerPad(numString, 4)
                    + app.centerPad(country.getName(), 30) 
                    + "|" + app.centerPad(country.getContinent(), 20)
                    + "|" + app.centerPad(country.getCountryCode(), 20) 
                    + "|" + app.centerPad(Integer.toString(country.getPopulation()), 20) 
                    + "|" + app.centerPad(Integer.toString(country.getSize()), 20) + "|\n";

            i++;
        }

        expected.append(countriesString + "\nType anything to contine to main menu: ");

        assertEquals(expected.toString(), app.getViewCountriesString());
    }

    @Test
    public void testMakeGameCountryList() {
        ArrayList<String> continentNames = new ArrayList<String>();
        continentNames.add("South America");

        ArrayList<Country> expected = app.getSouthAmerica().getCountries();
        ArrayList<Country> actual = app.makeGameCountryList(continentNames);

        assertTrue(listsAreEqual(expected, actual));

        continentNames.add("North America");
        expected.addAll(app.getNorthAmerica().getCountries());
        actual = app.makeGameCountryList(continentNames);

        assertTrue(listsAreEqual(expected, actual));


        
        continentNames.add("Europe");
        expected.addAll(app.getEurope().getCountries());
        actual = app.makeGameCountryList(continentNames);
        
        assertTrue(listsAreEqual(expected, actual));



        continentNames.add("Asia");
        expected.addAll(app.getAsia().getCountries());
        actual = app.makeGameCountryList(continentNames);

        assertTrue(listsAreEqual(expected, actual));



        continentNames.add("Oceania");
        expected.addAll(app.getOceania().getCountries());
        actual = app.makeGameCountryList(continentNames);

        assertTrue(listsAreEqual(expected, actual));



        continentNames.add("Africa");
        expected.addAll(app.getAfrica().getCountries());
        actual = app.makeGameCountryList(continentNames);

        assertTrue(listsAreEqual(expected, actual));

        continentNames = new ArrayList<String>();
        continentNames.add("All");
        actual = app.makeGameCountryList(continentNames);
        assertTrue(listsAreEqual(expected, actual));
    }


    @Test 
    public void testCapitalizeContinent() {
        assertEquals("Africa", app.capitalizeContinent("africa"));
        assertEquals("North America", app.capitalizeContinent("north america"));
        assertEquals("South America", app.capitalizeContinent("south america"));
        assertEquals("Oceania", app.capitalizeContinent("oceania"));
        assertEquals("Europe", app.capitalizeContinent("europe"));
        assertEquals("Asia", app.capitalizeContinent("asia"));
    }


    @Test
    public void testGetAllCountries() {
        ArrayList<Country> allCountries = new ArrayList<Country>();
        allCountries.addAll(app.getAfrica().getCountries());
        allCountries.addAll(app.getAsia().getCountries());
        allCountries.addAll(app.getEurope().getCountries());
        allCountries.addAll(app.getNorthAmerica().getCountries());
        allCountries.addAll(app.getOceania().getCountries());
        allCountries.addAll(app.getSouthAmerica().getCountries());

        assertEquals(allCountries, app.getAllCountries());
    }


    @Test 
    public void testCenterPad() {
        assertEquals("     test     ", app.centerPad("test", 14));
        assertEquals("     test      ", app.centerPad("test", 15));
        assertEquals("test", app.centerPad("test", 3));

    }


    @Test
    public void testAddCountry() {
        Country country1 = new Country("Country1", "C1", "Africa", 1, 1);
        Country country2 = new Country("Country2", "C2", "Asia", 2, 2);
        Country country3 = new Country("Country3", "C3", "Europe", 3, 3);
        Country country4 = new Country("Country4", "C4", "North America", 4, 4);
        Country country5 = new Country("Country5", "C5", "Oceania", 5, 5);
        Country country6 = new Country("Country6", "C6", "South America", 6, 6);

        ArrayList<Country> expected = new ArrayList<Country>();
        expected.addAll(app.getAfrica().getCountries());
        expected.add(country1);

        app.addCountry(country1);
        assertEquals(expected, app.getAfrica().getCountries());



        expected = new ArrayList<Country>();
        expected.addAll(app.getAsia().getCountries());
        expected.add(country2);

        app.addCountry(country2);
        assertEquals(expected, app.getAsia().getCountries());


        expected = new ArrayList<Country>();
        expected.addAll(app.getEurope().getCountries());
        expected.add(country3);

        app.addCountry(country3);
        assertEquals(expected, app.getEurope().getCountries());



        expected = new ArrayList<Country>();
        expected.addAll(app.getNorthAmerica().getCountries());
        expected.add(country4);

        app.addCountry(country4);
        assertEquals(expected, app.getNorthAmerica().getCountries());



        expected = new ArrayList<Country>();
        expected.addAll(app.getOceania().getCountries());
        expected.add(country5);

        app.addCountry(country5);
        assertEquals(expected, app.getOceania().getCountries());



        expected = new ArrayList<Country>();
        expected.addAll(app.getSouthAmerica().getCountries());
        expected.add(country6);

        app.addCountry(country6);
        assertEquals(expected, app.getSouthAmerica().getCountries());
    }

    @Test
    public void testRemoveFromContinent() {
        
        String originalFirstCountry = app.getAfrica().getCountries().get(0).getName();
        app.removeFromContinent(app.getAfrica().getCountries().get(0));

        assertTrue(!app.getAfrica().getCountries().get(0).getName().equals(originalFirstCountry));


        originalFirstCountry = app.getAsia().getCountries().get(0).getName();
        app.removeFromContinent(app.getAsia().getCountries().get(0));

        assertTrue(!app.getAsia().getCountries().get(0).getName().equals(originalFirstCountry));



        originalFirstCountry = app.getEurope().getCountries().get(0).getName();
        app.removeFromContinent(app.getEurope().getCountries().get(0));

        assertTrue(!app.getEurope().getCountries().get(0).getName().equals(originalFirstCountry));



        originalFirstCountry = app.getNorthAmerica().getCountries().get(0).getName();
        app.removeFromContinent(app.getNorthAmerica().getCountries().get(0));

        assertTrue(!app.getNorthAmerica().getCountries().get(0).getName().equals(originalFirstCountry));



        originalFirstCountry = app.getOceania().getCountries().get(0).getName();
        app.removeFromContinent(app.getOceania().getCountries().get(0));

        assertTrue(!app.getOceania().getCountries().get(0).getName().equals(originalFirstCountry));



        originalFirstCountry = app.getSouthAmerica().getCountries().get(0).getName();
        app.removeFromContinent(app.getSouthAmerica().getCountries().get(0));

        assertTrue(!app.getSouthAmerica().getCountries().get(0).getName().equals(originalFirstCountry));


    }


    @Test
    public void testRemoveCountry() {
        assertTrue(app.removeCountry("taiwan"));
        assertFalse(app.removeCountry("invalid country"));
    }


    @Test 
    public void testGetContinentMenuString() {
        String expected = " _______________________________________\n"
                        + "|          Select Continents            |\n"
                        + "|          _________________            |\n"
                        + "|                                       |\n"
                        + "|    0 - All Countries                  |\n"
                        + "|    1 - North America                  |\n"
                        + "|    2 - South America                  |\n"
                        + "|    3 - Europe                         |\n"
                        + "|    4 - Africa                         |\n"
                        + "|    5 - Asia                           |\n"
                        + "|    6 - Oceania                        |\n"
                        + "|_______________________________________|\n"
                        + "To select continents, type the numbers of the continents you want.\n"
                        + "Ex. For Europe and Africa, type 34\n";

            assertEquals(expected, app.getContinentMenuString());
    }


    @Test
    public void testGetMainMenuString() {
        String expected = " ___________________________\n"
                        + "|        MAIN MENU          |\n"
                        + "|       ___________         |\n"
                        + "|    'G' - Select Game      |\n"
                        + "|    'A' - Add Country      |\n"
                        + "|    'R' - Remove Country   |\n"
                        + "|    'V' - View Countries   |\n"
                        + "|___________________________|\n"
                        + "|    'S' - Save Data        |\n"
                        + "|    'L' - Load Data        |\n"
                        + "|    'E' - Exit Program     |\n"
                        + "|___________________________|";
        
        assertEquals(expected, app.getMainMenuString());
    }

    @Test 
    public void testGetGameSelectMenuString() {
        String expected = " ________________________________________\n"
                        + "|               SELECT GAME              |\n"
                        + "|             ______________             |\n"
                        + "|        'P' - Higher/Lower Populations  |\n"
                        + "|        'L' - Higher/Lower Landmass     |\n"
                        + "|        'T' - Type Countries            |\n"
                        + "|        'G' - Guessing Game             |\n"
                        + "|        'R' - Return to Main Menu       |\n"
                        + "|________________________________________|";
        
        assertEquals(expected, app.getGameSelectMenuString());
    }


    @Test
    public void testIsValidGameCommand() {
        assertTrue(app.isValidGameCommand("p"));
        assertFalse(app.isValidGameCommand("jlkjblkjbalwkjbeclakjwbecalkjklqawjec;a"));
    }

    @Test
    public void testIsValidContinent() {
        assertTrue(app.isValidContinent("africa"));
        assertFalse(app.isValidContinent("lkjbawlkbce"));
    }


    @Test
    public void testIsValidMainMenuCommand() {
        assertTrue(app.isValidMainMenuCommand("g"));
        assertFalse(app.isValidMainMenuCommand("jlkjblkjbalwkjbeclakjwbecalkjklqawjec;a"));
    }


    @Test
    public void testIsInteger() {
        assertTrue(app.isInteger("123456789"));
        assertFalse(app.isInteger("jlkjblkjbalwkjbeclakjwbecalkjklqawjec;a"));
    }


    @Test
    public void testSaveData() throws IOException {
        assertTrue(app.saveData("a"));
        assertTrue(app.saveData("r"));
        assertTrue(app.saveData("b"));
        assertFalse(app.saveData("awecawec"));
    }

    @Test
    public void testLoadData() {
        assertTrue(app.loadData("a"));
        assertTrue(app.loadData("r"));
        assertTrue(app.loadData("b"));
        assertFalse(app.loadData("awecawec"));
    }
}
