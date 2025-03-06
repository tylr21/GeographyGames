package model;

import java.io.IOException;
import java.util.ArrayList;

public class MainApp {
    
    Continent africa;
    Continent asia;
    Continent europe;
    Continent northAmerica;
    Continent oceania;
    Continent southAmerica;
    ArrayList<Country> addedCountries = new ArrayList<Country>();
    ArrayList<String> removedCountries = new ArrayList<String>();

    public MainApp() {
    }






    // EFFECTS: Returns an ArrayList of continent names created using numberInput
    public ArrayList<String> pickContinents(String numberInput) {
        return null;
    }




    // REQUIRES: c must be one of "p", "l", "t", "g", "r"
    // EFFECTS: Runs a game according to the given string
    public void manageGameSelectorChoice(String c, ArrayList<String> continentList) {

    }



    // EFFECTS: Returns a string of all countries and their fields
    public String getViewCountriesString() {
        return null;
    }


    // REQUIRES: Strings in the ArrayList must be one of the continent names:
    //          ("Africa", "Asia", "Europe", "North America", "Oceania", "South America") or "All"
    // EFFECTS: Combines and returns an ArrayList of the countries in the given continents
    public ArrayList<Country> makeGameCountryList(ArrayList<String> continentNames) {
        return null;
    }



    // REQUIRES: c is one of: ("africa", "asia", "europe", "north america", "oceania", "south america")
    //           not case sensitive
    // EFFECTS: Returns currect capitalization of the continent
    public String capitalizeContinent(String c) {
        return null;
    }

    
    // EFFECTS: Returns an ArrayList with every country from every continent
    public ArrayList<Country> getAllCountries() {
        return null;
    }

    // EFFECTS: Returns the given string centered between spaces to fill up totalSpace
    public String centerPad(String s, int totalSpace) {
        return null;
    }





    // ----------*** Add/Remove methods ***----------

    // MODIFIES: this, Continent
    // EFFECTS: Adds user inputted country to list of countries in correct Continent object
    public void addCountry(Country country) {
        
    }

    // MODIFIES: this, Continent
    // EFFECTS: Removes country from continent.countries
    public void removeFromContinent(Country country) {

    }

    // MODIFIES: this, Continent
    // EFFECTS: given a country's name, searches for that country in continents. If found, removes it and returns true.
    //          If no country with that name is found, it returns false.
    public Boolean removeCountry(String removedCountry) {
        return false;
    }


    // ----------*** Menu getters ***----------

    // EFFECTS: Returns string of the continent menu screen
    public String getContinentMenuString() {
        return null;
    }

    // EFFECTS: Returns string of the main menu screen
    public String getMainMenuString() {
        return null;
    }

    // EFFECTS: Returns string of the game select menu screen
    public String getGameSelectMenuString() {
        return null;
    }



    // ----------*** Validity checkers ***----------

    // EFFECTS: Returns true if command is a valid command in the game select menu
    public Boolean isValidGameCommand(String command) {
        return false;
    }

    // EFFECTS: Returns true if continent is one of the valid continents
    public Boolean isValidContinent(String continent) {
        return false;
    }

    // EFFECTS: Returns true if command is a valid command in the main menu
    public Boolean isValidMainMenuCommand(String command) {
        return false;
    }

    // EFFECTS: Returns true if a given string contains only numbers
    public Boolean isInteger(String intString) {
        return false;
    }



    // ----------*** Persistence ***----------

    // MODIFIES: data
    // EFFECTS: If c is a valid saveData command, saves data to file and returns true. Otherwise, returns false.
    public Boolean saveData(String c) throws IOException {
        return false;
    }

    // MODIFIES: this
    // EFFECTS: If c is a valid loadData command, loads data from file and returns true. Otherwise, returns false.
    public Boolean loadData(String c) {
        return false;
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