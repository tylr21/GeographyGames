package model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import persistence.LoadData;
import persistence.SaveData;
import ui.GuessCountryRunner;
import ui.HLRunner;
import ui.TypeCountriesRunner;

public class MainApp {
    
    Continent africa;
    Continent asia;
    Continent europe;
    Continent northAmerica;
    Continent oceania;
    Continent southAmerica;
    ArrayList<Country> addedCountries;
    ArrayList<String> removedCountries;


    public MainApp() {
        africa = new Continent("Africa");
        asia = new Continent("Asia");
        europe = new Continent("Europe");
        northAmerica = new Continent("North America");
        oceania = new Continent("Oceania");
        southAmerica = new Continent("South America");

        addedCountries = new ArrayList<Country>();
        removedCountries = new ArrayList<String>();
    }

    // EFFECTS: Returns an ArrayList of continent names created using numberInput
    public ArrayList<String> pickContinents(String numberInput) {

        ArrayList<String> continents = new ArrayList<String>();

        for (int i = 0; i < numberInput.length(); i++) {
            char command = numberInput.charAt(i);

            if (command == '0') {
                continents.add("All");
                return continents;
            } else if (command == '1' && !continents.contains("North America")) {
                continents.add("North America");
            } else if (command == '2' && !continents.contains("South America")) {
                continents.add("South America");
            } else if (command == '3' && !continents.contains("Europe")) {
                continents.add("Europe");
            } else if (command == '4' && !continents.contains("Africa")) {
                continents.add("Africa");
            } else if (command == '5' && !continents.contains("Asia")) {
                continents.add("Asia");
            } else if (command == '6' && !continents.contains("Oceania")) {
                continents.add("Oceania");
            }
        }
        
        return continents;
    }




    // REQUIRES: c must be one of "p", "l", "t", "g", "r"
    // EFFECTS: Runs a game according to the given string
    public void manageGameSelectorChoice(String c, ArrayList<String> continentList) {
        if (c.equals("p")) {
            new HLRunner(makeGameCountryList(continentList), "Population");
        } else if (c.equals("l")) {
            new HLRunner(makeGameCountryList(continentList), "Size");
        } else if (c.equals("t")) {
            new TypeCountriesRunner(makeGameCountryList(continentList));
        } else if (c.equals("g")) {
            new GuessCountryRunner(makeGameCountryList(continentList));
        }
    }



    // EFFECTS: Returns a string of all countries and their fields
    public String getViewCountriesString() {
        ArrayList<Country> allCountries = getAllCountries();
        
        StringBuilder result = new StringBuilder();
        String separator = "-";

        result.append("|    "
                + centerPad("Name", 29) + "|"
                + centerPad("Continent", 20) + "|"
                + centerPad("Country Code", 20) + "|"
                + centerPad("Population", 20) + "|"
                + centerPad("Size", 20) + "|\n");
        result.append(separator.repeat(119) + "\n");
 
        int i = 1;
        for (Country country : allCountries) {
            String numString = i + ".";
            result.append(
                    centerPad(numString, 4)
                    + centerPad(country.getName(), 30) 
                    + "|" + centerPad(country.getContinent(), 20)
                    + "|" + centerPad(country.getCountryCode(), 20) 
                    + "|" + centerPad(Integer.toString(country.getPopulation()), 20) 
                    + "|" + centerPad(Integer.toString(country.getSize()), 20) + "|\n"); 

            i++;
        }

        result.append("\nType anything to contine to main menu: ");

        return result.toString();
    }



    // REQUIRES: Strings in the ArrayList must be one of the continent names:
    //          ("Africa", "Asia", "Europe", "North America", "Oceania", "South America") or "All"
    // EFFECTS: Combines and returns an ArrayList of the countries in the given continents
    public ArrayList<Country> makeGameCountryList(ArrayList<String> continentNames) {

        ArrayList<Country> countryList = new ArrayList<Country>();

        if (continentNames.contains("All")) {
            countryList = getAllCountries();
            Collections.shuffle(countryList);
            return countryList;
        }

        for (String continent : continentNames) {
            if (continent.equals("Africa")) {
                countryList.addAll(africa.getCountries());
            } else if (continent.equals("Asia")) {
                countryList.addAll(asia.getCountries());
            } else if (continent.equals("Europe")) {
                countryList.addAll(europe.getCountries());
            } else if (continent.equals("North America")) {
                countryList.addAll(northAmerica.getCountries());
            } else if (continent.equals("Oceania")) {
                countryList.addAll(oceania.getCountries());
            } else { // South america
                countryList.addAll(southAmerica.getCountries());
            }
        }

        Collections.shuffle(countryList);
        return countryList;
    }



    // REQUIRES: c is one of: ("africa", "asia", "europe", "north america", "oceania", "south america")
    //           not case sensitive
    // EFFECTS: Returns currect capitalization of the continent
    public String capitalizeContinent(String c) {

        c = c.toLowerCase();

        if (c.equals("africa")) {
            return "Africa";
        } else if (c.equals("asia")) {
            return "Asia";
        } else if (c.equals("europe")) {
            return "Europe";
        } else if (c.equals("north america")) {
            return "North America";
        } else if (c.equals("oceania")) {
            return "Oceania";
        } else {
            return "South America";
        }
    }

    
    // EFFECTS: Returns an ArrayList with every country from every continent
    public ArrayList<Country> getAllCountries() {
        ArrayList<Country> allCountries = new ArrayList<Country>();
        allCountries.addAll(africa.getCountries());
        allCountries.addAll(asia.getCountries());
        allCountries.addAll(europe.getCountries());
        allCountries.addAll(northAmerica.getCountries());
        allCountries.addAll(oceania.getCountries());
        allCountries.addAll(southAmerica.getCountries());

        return allCountries;
    }

    // EFFECTS: Returns the given string centered between spaces to fill up totalSpace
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





    // ----------*** Add/Remove methods ***----------

    // MODIFIES: this, Continent
    // EFFECTS: Adds user inputted country to list of countries in correct Continent object
    public void addCountry(Country country) {
        String continent = country.getContinent();

        addedCountries.add(country);

        if (continent.equals("Africa")) {
            africa.addCountry(country);
        } else if (continent.equals("Asia")) {
            asia.addCountry(country);
        } else if (continent.equals("Europe")) {
            europe.addCountry(country);
        } else if (continent.equals("North America")) {
            northAmerica.addCountry(country);
        } else if (continent.equals("Oceania")) {
            oceania.addCountry(country);
        } else { // South america
            southAmerica.addCountry(country);
        }
    }

    // MODIFIES: this, Continent
    // EFFECTS: Removes country from continent.countries
    public void removeFromContinent(Country country) {
        String continent = country.getContinent();

        if (continent.equals("Africa")) {
            africa.removeCountry(country);
        } else if (continent.equals("Asia")) {
            asia.removeCountry(country);
        } else if (continent.equals("Europe")) {
            europe.removeCountry(country);
        } else if (continent.equals("North America")) {
            northAmerica.removeCountry(country);
        } else if (continent.equals("Oceania")) {
            oceania.removeCountry(country);
        } else { // South america
            southAmerica.removeCountry(country);
        }
    }

    // MODIFIES: this, Continent
    // EFFECTS: given a country's name, searches for that country in continents. If found, removes it and returns true.
    //          If no country with that name is found, it returns false.
    public Boolean removeCountry(String removedCountry) {

        for (Country c : getAllCountries()) {
            if (removedCountry.equals(c.getName().toLowerCase())) {
                removedCountries.add(removedCountry);
                removeFromContinent(c);
                return true;
            }
        }

        return false;
    }


    // ----------*** Menu getters ***----------

    // EFFECTS: Returns string of the continent menu screen
    public String getContinentMenuString() {
        return " _______________________________________\n"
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
    }

    // EFFECTS: Returns string of the main menu screen
    public String getMainMenuString() {
        return    " ___________________________\n"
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
    }

    // EFFECTS: Returns string of the game select menu screen
    public String getGameSelectMenuString() {
        return    " ________________________________________\n"
                + "|               SELECT GAME              |\n"
                + "|             ______________             |\n"
                + "|        'P' - Higher/Lower Populations  |\n"
                + "|        'L' - Higher/Lower Landmass     |\n"
                + "|        'T' - Type Countries            |\n"
                + "|        'G' - Guessing Game             |\n"
                + "|        'R' - Return to Main Menu       |\n"
                + "|________________________________________|";
    }



    // ----------*** Validity checkers ***----------

    // EFFECTS: Returns true if command is a valid command in the game select menu
    public Boolean isValidGameCommand(String command) {
        ArrayList<String> validCommands = new ArrayList<String>();
        Collections.addAll(validCommands, "p", "l", "t", "g", "r");

        return validCommands.contains(command);
    }

    // EFFECTS: Returns true if continent is one of the valid continents
    public Boolean isValidContinent(String continent) {
        ArrayList<String> continentNames = new ArrayList<String>();
        Collections.addAll(continentNames, "africa", "asia", "europe", "north america","oceania","south america");

        return continentNames.contains(continent);
    }

    // EFFECTS: Returns true if command is a valid command in the main menu
    public Boolean isValidMainMenuCommand(String command) {
        ArrayList<String> validCommands = new ArrayList<String>();
        Collections.addAll(validCommands, "g", "a", "r", "v", "s", "l", "e");

        return validCommands.contains(command);
    }

    // EFFECTS: Returns true if a given string contains only numbers
    public Boolean isInteger(String intString) {
        try {
            Integer.parseInt(intString);
            return true;
        } catch (Exception e) {
            return false; 
        }
    }



    // ----------*** Persistence ***----------

    // MODIFIES: data
    // EFFECTS: If c is a valid saveData command, saves data to file and returns true. Otherwise, returns false.
    public Boolean saveData(String c) throws IOException {
        if (c.equals("a") || c.equals("r") || c.equals("b")) {
            new SaveData(addedCountries, removedCountries, c);
            return true;
        } else {
            return false;
        }
    }

    // MODIFIES: this
    // EFFECTS: If c is a valid loadData command, loads data from file and returns true. Otherwise, returns false.
    public Boolean loadData(String c) {
        if (c.equals("a") || c.equals("r") || c.equals("b")) {
            new LoadData(africa.getCountries(), asia.getCountries(), europe.getCountries(), 
            northAmerica.getCountries(), oceania.getCountries(), southAmerica.getCountries(), c);
            return true;
        } else {
            return false;
        }
    }


    // The following are all getters, only used in testing.
    public Continent getAfrica() {
        return africa;
    }

    public Continent getAsia() {
        return asia;
    }

    public Continent getEurope() {
        return europe;
    }

    public Continent getNorthAmerica() {
        return northAmerica;
    }

    public Continent getOceania() {
        return oceania;
    }

    public Continent getSouthAmerica() {
        return southAmerica;
    }

    public ArrayList<Country> getAddedCountries() {
        return addedCountries;
    }

    public ArrayList<String> getRemovedCountries() {
        return removedCountries;
    }
}
