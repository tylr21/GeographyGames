package ui;

import java.io.IOException;
import java.util.*;

import model.Country;
import model.Event;
import model.EventLog;
import model.MainApp;
import persistence.LoadData;
import persistence.SaveData;

// Represents the user interface, combines all of the code to have the menus and games
public class App {
    
    private MainApp app;

    // EFFECTS: Calls the runApp method
    public App() throws IOException {
        app = new MainApp();
        runApp();
    }

    // MODIFIES: MainApp
    // EFFECTS: Runs the app: displays games/menus and handles user interaction
    public void runApp() throws IOException {

        while (true) { // Loops until broken by Quit

            String mmChoice = runMainMenu();

            if (mmChoice.equals("g")) {  // Select game
                manageChoiceG();

            } else if (mmChoice.equals("a")) { // Add country
    
                app.addCountry(getUserCountry());
                System.out.print("Type anything to contine to main menu: ");
                getUserInput();
    
            } else if (mmChoice.equals("r")) { // Remove country
                removeCountry();
            } else if (mmChoice.equals("v")) { // View countries
                System.out.println(app.getViewCountriesString());
                getUserInput();
            } else if (mmChoice.equals("s")) { // Save data
                runSaveData();
            } else if (mmChoice.equals("l")) { // Load data
                runLoadData();
            } else if (mmChoice.equals("e")) { // Quit
                break;
            }
        }

        printLog();
    }


    // MODIFIES: addedCountries.json or removedCountries.json
    // EFFECTS: Saves inputted data to json file
    public void runSaveData() throws IOException {
        while (true) {
            System.out.println(SaveData.saveOptionsString());
            System.out.println("Enter Command: ");
            String input = getUserInput().toLowerCase();
            
            if (app.saveData(input)) {
                break;
            } else {
                System.out.println("Invalid command. Try again.");                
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
            if (app.loadData(input)) {
                break;
            } else {
                System.out.println("Invalid command. Try again.");
            }
        }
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
            System.out.print("Continent: ");
            continent = getUserInput().toLowerCase();

            if (app.isValidContinent(continent)) {
                continent = app.capitalizeContinent(continent);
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


    // MODIFIES: Continent
    // EFFECTS: Removes user inputted country from list of countries
    public void removeCountry() {

        System.out.println("What is the name of the country you would like to remove?");

        while (true) {
            String removedCountry = getUserInput().toLowerCase();

            if (removedCountry.equals("r")) {
                break;
            } else {

                if (app.removeCountry(removedCountry)) { // Valid country
                    System.out.println("Removed!");
                    break;
                } else {
                    System.out.println("Invalid country, Please try again. (or press R to return to Main Menu)");
                }
            }
        }
    }


    // ----------** Main Menu Methods **----------
    // EFFECTS: Runs the main menu returning one of: "g", "a", "r", "v", "s", "l", "e"
    public String runMainMenu() {
        
        while (true) {
            printMainMenu();
            System.out.print("\nEnter Command: ");
            String userCommand = getUserInput().toLowerCase();

            if (app.isValidMainMenuCommand(userCommand)) {
                return userCommand;
            } 
            System.out.println("Invalid command, please try again.");
        }
    }


    // EFFECTS: Runs the game selector menu returning one of: "p", "l", "t", "g", "r"
    public String runGameSelector() {

        while (true) {
            printGameSelectMenuString();
            System.out.print("\nEnter Command: ");
            String userCommand = getUserInput().toLowerCase();

            if (app.isValidGameCommand(userCommand)) {
                return userCommand;
            } 

            System.out.println("Invalid command, please try again.");
        }
    }


    // ----------** General Methods **----------
    // EFFECTS: Returns what is typed by the user
    public String getUserInput() {
        Scanner s = new Scanner(System.in);
        return s.nextLine();
    }

    // EFFECTS: Returns an integer string from the user
    public int getUserIntInput() {
        while (true) {
            String numString = getUserInput();
            if (app.isInteger(numString)) {
                return Integer.parseInt(numString);
            }
            System.out.print("Not a number, please try again: ");
        }
    }

    // EFFECTS: Runs game select menu and runs game based off of choice
    public void manageChoiceG() {
        String game = runGameSelector().toLowerCase();
        if (!game.equals("r")) {
            printContinentMenuString();
            String numberInput = Integer.toString(getUserIntInput());
            app.manageGameSelectorChoice(game, app.pickContinents(numberInput));
        }
    }

    // EFFECTS: Returns string of the main menu screen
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

    
    // EFFECTS: Returns string of the game select menu screen
    public void printGameSelectMenuString() {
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


    // EFFECTS: Returns string of the continent menu screen
    public void printContinentMenuString() {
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
                + "|_______________________________________|\n"
                + "To select continents, type the numbers of the continents you want.\n"
                + "Ex. For Europe and Africa, type 34\n");
    }

    // EFFECTS: Prints logged events to terminal
    public void printLog() {
        System.out.println("------END LOG------\n");
        for (Event e : EventLog.getInstance()) {
            System.out.println(e.toString());
            System.out.println();
        }
    }
}