package ui;

import java.util.*;

import model.Continent;
import model.Country;

// Represents the user interface, combines all of the code to have the menus and games
public class App {

    ArrayList<Country> countryList; 
    
    Continent africa = new Continent("Africa");
    Continent asia = new Continent("Asia");
    Continent europe = new Continent("Europe");
    Continent northAmerica = new Continent("North America");
    Continent oceania = new Continent("Oceania");
    Continent southAmerica = new Continent("South America");


    // EFFECTS: Calls the runApp method
    public App() {
    }

    // EFFECTS: Runs the entire app
    public void runApp() {
    }





    // EFFECTS: Runs the main menu returning one of: "G", "A", "V", "Q" (not case sensitive)
    public String runMainMenu() {
        return "";
    }

    // EFFECTS: Runs the game selector menu returning one of: "P", "S", "T", "G" (not case sensitive)
    public String runGameSelector() {
        return "";
    }



    // EFFECTS: Gets input from user and returns an ArrayList of continent names
    public ArrayList<String> pickContinents() {
        ArrayList<String> placeHolder = new ArrayList<String>();
        return placeHolder;
    }

    // REQUIRES: Strings in the ArrayList must be one of the continent names
    // MODIFIES: this
    // EFFECTS: Combines and returns an ArrayList of the countries in the given continents
    public ArrayList<Country> makeGameCountryList(ArrayList<String> continentNames) {
        ArrayList<Country> placeHolder = new ArrayList<Country>();
        return placeHolder;
    }


    // TODO 
    // MODIFIES: Continent.countries
    // EFFECTS: Adds user inputted country to list of countries in given Continent object
    public void addCountry() {
    }

    // EFFECTS: Returns what is typed by the user
    public String getUserInput() {
        return "";
    }
}