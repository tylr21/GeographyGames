package ui;

import java.io.IOException;
import java.util.*;

import model.Continent;
import model.Country;
import persistence.LoadData;
import persistence.SaveData;

// Represents the user interface, combines all of the code to have the menus and games
public class App {
    
    Continent africa = new Continent("Africa");
    Continent asia = new Continent("Asia");
    Continent europe = new Continent("Europe");
    Continent northAmerica = new Continent("North America");
    Continent oceania = new Continent("Oceania");
    Continent southAmerica = new Continent("South America");

    ArrayList<Country> addedCountries = new ArrayList<Country>();
    ArrayList<String> removedCountries = new ArrayList<String>();

    // EFFECTS: Calls the runApp method
    public App() throws IOException {
        runApp();
    }

    // EFFECTS: Runs the app: displays games/menus and handles user interaction
    public void runApp() throws IOException {

        while (true) { // Loops until broken by Quit

            String mmChoice = runMainMenu();

            if (mmChoice.equals("g")) {  // Select game
    
                manageGameSelectorChoice(runGameSelector().toLowerCase());
    
            } else if (mmChoice.equals("a")) { // Add country
    
                addCountry(getUserCountry());
                System.out.println("");
                System.out.print("Type anything to contine to main menu: ");
                getUserInput();
    
            } else if (mmChoice.equals("r")) { // Remove country
                removeCountry();
            } else if (mmChoice.equals("v")) { // View countries
                runViewCountries();
            } else if (mmChoice.equals("s")) { // Save data
                runSaveData();
            } else if (mmChoice.equals("l")) { // Load data
                runLoadData();
            } else if (mmChoice.equals("e")) { // Quit
                System.exit(0);
            }
        }
    }

    // MODIFIES: addedCountries.json or removedCountries.json
    // EFFECTS: Saves inputted data to json file
    public void runSaveData() throws IOException {
        while (true) {
            System.out.println(SaveData.saveOptionsString());
            System.out.println("Enter Command: ");

            String input = getUserInput().toLowerCase();
            if (input.equals("a") || input.equals("r") || input.equals("b")) {
                new SaveData(addedCountries, removedCountries, input);
                break;
            } else {
                System.out.println("That is not a valid command, try again.");
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: Loads saved data from json file
    public void runLoadData() {
        while (true) {
            System.out.println(LoadData.loadOptionsString());
            System.out.println("Enter Command: ");
            String input = getUserInput().toLowerCase();
            if (input.equals("a") || input.equals("r") || input.equals("b")) {
                new LoadData(africa.getCountries(), asia.getCountries(), europe.getCountries(), 
                northAmerica.getCountries(), oceania.getCountries(), southAmerica.getCountries(), input);
                break;
            } else {
                System.out.println("That is not a valid command, try again.");
            }
        }
    }

    // EFFECTS: Prints all countries and waits for user input
    public void runViewCountries() {
        printCountries();
        System.out.println("");
        System.out.print("Type anything to contine to main menu: ");
        getUserInput();
    }

    // -----** Game Setup Methods **-----
    // EFFECTS: Gets input from user and returns an ArrayList of continent names
    public ArrayList<String> pickContinents() {
        ArrayList<String> continents = new ArrayList<String>();
        printContinentMenu();
        String numberInput = Integer.toString(getUserIntInput());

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

    // EFFECTS: Prints the commands for the continent picker 
    public void printContinentMenu() {
        System.out.println(
                  " _______________________________________\n"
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
                + "|_______________________________________|");
        System.out.println("To select continents, type the numbers of the continents you want.");
        System.out.println("Ex. For Europe and Africa, type 34");
        System.out.println();
    }


    // REQUIRES: Strings in the ArrayList must be one of the continent names:
    //          ("Africa", "Asia", "Europe", "North America", "Oceania", "South America") or "All"
    // MODIFIES: this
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
            } else if (continent.equals("South America")) {
                countryList.addAll(southAmerica.getCountries());
            }
        }

        Collections.shuffle(countryList);
        return countryList;
    }


        // ----------** Add/Remove Country Methods **----------
    // EFFECTS: Asks user questions and returns a country
    public Country getUserCountry() {
        System.out.print("Country Name: ");
        String name = getUserInput();

        System.out.print("Country Code: ");
        String countryCode = getUserInput().toUpperCase();


        String continent; 
        while (true) {
            ArrayList<String> continentNames = new ArrayList<String>();
            Collections.addAll(continentNames, "africa", "asia", "europe", "north america","oceania","south america");

            System.out.print("Continent: ");
            continent = getUserInput();

            if (continentNames.contains(continent.toLowerCase())) {
                continent = capitalizeContinent(continent);
                break;
            } else {
                System.out.println("Invalid continent name. Please try again.");
            }
        }

        System.out.print("Population: ");
        int population = getUserIntInput();
        
        System.out.print("Size (Km^2): ");
        int size = getUserIntInput();
        
        return new Country(name, countryCode, continent, population, size);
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


    // MODIFIES: Continent
    // EFFECTS: Adds user inputted country to list of countries in given Continent object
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
        } else if (continent.equals("South America")) {
            southAmerica.addCountry(country);
        }
    }


    // MODIFIES: Continent
    // EFFECTS: Removes user inputted country from list of countries
    public void removeCountry() {
        String continent = "";
        Country country = null;
        
        System.out.println("What is the name of the country you would like to remove?");

        while (true) {
            String removedCountry = getUserInput().toLowerCase();

            if (removedCountry.equals("r")) {
                break;
            }

            for (Country c : getAllCountries()) {
                if (removedCountry.equals(c.getName().toLowerCase())) {
                    continent = c.getContinent();
                    country = c;
                    removedCountries.add(removedCountry);
                    break;
                }
            }


            if (continent.equals("")) {
                System.out.println("Invalid country, Please try again. (or press R to return to Main Menu)");
            } else {
                break;
            }
        }

        removeFromContinent(continent, country);
    }

    // MODIFIES: Continent
    // EFFECTS: Removes country from continent.countries
    public void removeFromContinent(String continent, Country country) {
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
        } else if (continent.equals("South America")) {
            southAmerica.removeCountry(country);
        }

        if (!continent.equals("")) {
            System.out.println("Removed!");
        }
    }




    // ----------** Main Menu Methods **----------
    // EFFECTS: Runs the main menu returning one of: "g", "a", "r", "v", "s", "l", "e"
    public String runMainMenu() {
        ArrayList<String> validCommands = new ArrayList<String>();
        Collections.addAll(validCommands, "g", "a", "r", "v", "s", "l", "e");
        
        while (true) {
            printMainMenu();
            System.out.println();
            System.out.print("Enter Command: ");
            String userCommand = getUserInput().toLowerCase();

            if (validCommands.contains(userCommand)) {
                return userCommand;
            } 
            System.out.println("Invalid command, please try again.");
        }
    }

    // EFFECTS: Prints the main menu
    public void printMainMenu() {
        System.out.println(
                  " ___________________________\n"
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
                + "|___________________________|");
    }



    // ----------** Game Select Menu Methods **----------
    // EFFECTS: Runs the game selector menu returning one of: "p", "l", "t", "g", "r"
    public String runGameSelector() {
        ArrayList<String> validCommands = new ArrayList<String>();
        Collections.addAll(validCommands, "p", "l", "t", "g", "r");
        
        while (true) {
            printGameSelectorMenu();
            System.out.println();
            System.out.print("Enter Command: ");
            String userCommand = getUserInput().toLowerCase();

            if (validCommands.contains(userCommand)) {
                return userCommand;
            } 

            System.out.println("Invalid command, please try again.");
        }
    }

    // EFFECTS: Prints the game selector menu
    public void printGameSelectorMenu() {
        System.out.println(
                  " ________________________________________\n"
                + "|               SELECT GAME              |\n"
                + "|             ______________             |\n"
                + "|        'P' - Higher/Lower Populations  |\n"
                + "|        'L' - Higher/Lower Landmass     |\n"
                + "|        'T' - Type Countries            |\n"
                + "|        'G' - Guessing Game             |\n"
                + "|        'R' - Return to Main Menu       |\n"
                + "|________________________________________|");
    }

    // REQUIRES: c must be one of "p", "l", "t", "g", "r"
    // EFFECTS: Runs a game according to the given string
    public void manageGameSelectorChoice(String c) {
        if (c.equals("p")) {
            new HLRunner(makeGameCountryList(pickContinents()), "Population");
        } else if (c.equals("l")) {
            new HLRunner(makeGameCountryList(pickContinents()), "Size");
        } else if (c.equals("t")) {
            new TypeCountriesRunner(makeGameCountryList(pickContinents()));
        } else if (c.equals("g")) {
            new GuessCountryRunner(makeGameCountryList(pickContinents()));
        }
    }


    // ----------** General Methods **----------
    // EFFECTS: Makes an ArrayList with every country from every continent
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

    // EFFECTS: Returns what is typed by the user
    public String getUserInput() {
        Scanner s = new Scanner(System.in);
        return s.nextLine();
    }

    // EFFECTS: Checks if a given string contains only numbers
    public Boolean isInteger(String intString) {
        try {
            Integer.parseInt(intString);
            return true;
        } catch (Exception e) {
            return false; 
        }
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

    // EFFECTS: Returns an integer string from the user
    public int getUserIntInput() {
        while (true) {
            String numString = getUserInput();
            if (isInteger(numString)) {
                return Integer.parseInt(numString);
            }
            System.out.print("Not a number, please try again: ");
        }
    }

    // EFFECTS: Prints all countries and their fields
    public void printCountries() {
        ArrayList<Country> allCountries = getAllCountries();
        
        System.out.println(
                "|    "
                + centerPad("Name", 29) + "|"
                + centerPad("Continent", 20) + "|"
                + centerPad("Country Code", 20) + "|"
                + centerPad("Population", 20) + "|"
                + centerPad("Size", 20) + "|"
        );
        
        String separator = "-";
        System.out.println(separator.repeat(119));
        int i = 1;
        for (Country country : allCountries) {
            String numString = Integer.toString(i) + ".";
            System.out.println(
                    centerPad(numString, 4)
                    + centerPad(country.getName(), 30) 
                    + "|" + centerPad(country.getContinent(), 20)
                    + "|" + centerPad(country.getCountryCode(), 20) 
                    + "|" + centerPad(Integer.toString(country.getPopulation()), 20) 
                    + "|" + centerPad(Integer.toString(country.getSize()), 20) + "|"); 

            i++;
        }
    }
}