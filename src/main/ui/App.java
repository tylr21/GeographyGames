package ui;

import java.util.*;

import model.Continent;
import model.Country;

// Represents the user interface, combines all of the code to have the menus and games
public class App {
    
    Continent africa = new Continent("Africa");
    Continent asia = new Continent("Asia");
    Continent europe = new Continent("Europe");
    Continent northAmerica = new Continent("North America");
    Continent oceania = new Continent("Oceania");
    Continent southAmerica = new Continent("South America");


    // EFFECTS: Calls the runApp method
    public App() {
        runApp();
    }

    // EFFECTS: Runs the app: displays games/menus and handles user interaction
    public void runApp() {

        while (true) { // Loops until broken by Quit

            String mmChoice = runMainMenu().toLowerCase();

            if (mmChoice == "g") {  // Select game
    
                manageGameSelectorChoice(runGameSelector().toLowerCase());
    
            } else if (mmChoice == "A") { // Add country
    
                addCountry(getUserCountry());
    
            } else if (mmChoice == "V") { // View countries
    
                printCountries();
    
            } else if (mmChoice == "Q") { // Quit
                System.exit(0);
            }
        }
    }







    

    // EFFECTS: Gets input from user and returns an ArrayList of continent names
    public ArrayList<String> pickContinents() {
        ArrayList<String> placeHolder = new ArrayList<String>();
        return placeHolder;
    }

    // REQUIRES: Strings in the ArrayList must be one of the continent names:
    //          ("Africa", "Asia", "Europe", "North America", "Oceania", "South America") or "All"
    // MODIFIES: this
    // EFFECTS: Combines and returns an ArrayList of the countries in the given continents
    public ArrayList<Country> makeGameCountryList(ArrayList<String> continentNames) {
        ArrayList<Country> placeHolder = new ArrayList<Country>();
        return placeHolder;
    }

    // EFFECTS: Prints all countries and their fields
    public void printCountries() {
        ArrayList<Country> allCountries = new ArrayList<Country>();
        allCountries.addAll(africa.getCountries());
        allCountries.addAll(asia.getCountries());
        allCountries.addAll(europe.getCountries());
        allCountries.addAll(northAmerica.getCountries());
        allCountries.addAll(oceania.getCountries());
        allCountries.addAll(southAmerica.getCountries());

        int i = 1;

        System.out.println(
            centerPad("Name", 23) + "|" +
            centerPad("Continent", 20) + "|" +
            centerPad("Country Code", 20) + "|" +
            centerPad("Population", 20) + "|" +
            centerPad("Size", 20) + "|"
        );
        
        String separator = "-";
        System.out.println(separator.repeat(108)); 

        for (Country country : allCountries) {
            System.out.println(
                i + ". " + 
                centerPad(country.getName(), 20) + 
                "|" + centerPad(country.getContinent(), 20) +
                "|" + centerPad(country.getCountryCode(), 20) + 
                "|" + centerPad(Integer.toString(country.getPopulation()), 20) + 
                "|" + centerPad(Integer.toString(country.getSize()), 20) + "|"); 

                i++;
        }
    }



    // EFFECTS: Asks user questions and returns a country
    public Country getUserCountry() {
        Country placeHolder = new Country("a", "a", "a", 0, 0);
        return placeHolder;
    }


    // MODIFIES: Continent
    // EFFECTS: Adds user inputted country to list of countries in given Continent object
    public void addCountry(Country country) {
        String continent = country.getContinent();

        if (continent == "Africa") {
            africa.addCountry(country);
        } else if (continent == "Asia") {
            asia.addCountry(country);
        } else if (continent == "Europe") {
            europe.addCountry(country);
        } else if (continent == "North America") {
            northAmerica.addCountry(country);
        } else if (continent == "Oceania") {
            oceania.addCountry(country);
        } else if (continent == "South America") {
            southAmerica.addCountry(country);
        }
    }





    // ** Main Menu Methods **
    // EFFECTS: Runs the main menu returning one of: "G", "A", "V", "Q" (not case sensitive)
    public String runMainMenu() {
        return "";
    }

    public void printMainMenu() {
        System.out.println(
            " ___________________________\n" +
            "|        MAIN MENU          |\n" +
            "|       ___________         |\n" +
            "|    'G' - Select Game      |\n" +
            "|    'A' - Add Country      |\n" +
            "|    'V' - View Countries   |\n" +
            "|    'Q' - Quit Program     |\n" +
            "|___________________________|");
    }



    // ** Game Select Menu Methods ** 
    // EFFECTS: Runs the game selector menu returning one of: "P", "L", "T", "G", "R" (not case sensitive)
    public String runGameSelector() {
        return "";
    }

    public void printGameSelectorMenu() {
        System.out.println(
            " ________________________________________\n" +
            "|               SELECT GAME              |\n" +
            "|             ______________             |\n" +
            "|        'P' - Higher/Lower Populations  |\n" +
            "|        'L' - Higher/Lower Landmass     |\n" +
            "|        'T' - Type Countries            |\n" +
            "|        'G' - Guessing Game             |\n" +
            "|        'R' - Return                    |\n" +
            "|________________________________________|");
    }

    // REQUIRES: c must be one of "P", "L", "T", "G", "R" (not case sensitive)
    // EFFECTS: Runs a game according to the given string
    public void manageGameSelectorChoice(String c) {
        if (c == "p") {
            new HigherLowerPop(makeGameCountryList(pickContinents()));
        } else if (c == "l") {
            new HigherLowerSize(makeGameCountryList(pickContinents()));
        } else if (c == "t") {
            new TypeCountries(makeGameCountryList(pickContinents()));
        } else if (c == "g") {
            new GuessCountry(makeGameCountryList(pickContinents()));
        } else {
            // Back to main menu, figure out how
        }
    }


    // EFFECTS: Returns what is typed by the user
    public String getUserInput() {
        Scanner s = new Scanner(System.in);
        return s.nextLine();
    }

    // Returns the given string centered between spaces to fill up totalSpace
    public String centerPad(String s, int totalSpace) {
        int padding =  totalSpace - s.length();
        String padChar = " ";

        
        if (padding <= 0) {
            return s;
        } else {
            if (padding % 2 == 0) {
                return padChar.repeat(padding / 2) + s + padChar.repeat(padding / 2);
            } else {
                return padChar.repeat(padding / 2 + 1) + s + padChar.repeat(padding / 2);
            }
        }

   }
}