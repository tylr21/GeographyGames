package ui;

import java.util.ArrayList;
import java.util.Collections;

import model.Country;

// Represents the country typing game
public class TypeCountriesRunner extends GameUI {

    private ArrayList<Country> countryList;
    private int totalCountries;
    private int score;

    // EFFECTS: Introduces game, initializes totalCountries & countryList, and runs game
    public TypeCountriesRunner(ArrayList<Country> countryList) {
        this.totalCountries = countryList.size();
        this.countryList = countryList;
        this.score = 0;

        System.out.println(totalCountries);
        introduceGame();
        runGame();
    }

    // MODIFIES: this
    // EFFECTS: Runs the country typing game
    @Override
    public void runGame() {

        System.out.println("Begin!");

        while (true) {

            String userGuess = getUserInput().toLowerCase();
            int userInputIndex = getCountryIndex(userGuess);

            if (userGuess.equals("q") || userGuess.equals("e")) {
                manageExits(userGuess);
                break;
            } else if (userInputIndex == -1) {
                System.out.println("That is not a valid country, please try again.");
                System.out.println();
            } else {
                score++;
                System.out.println("Score: " + score + " / " + totalCountries);
                System.out.println();
                this.countryList.remove(userInputIndex);
            }

            if (score == totalCountries) {
                System.out.println("You have named all the countries! Well done!");
                keyToContinue();
                break;
            }
        }
    }

    // EFFECTS: Returns the index of the country in countryList with the same name as given input. -1 if not found.
    public int getCountryIndex(String input) {

        for (int i = 0; i < countryList.size(); i++) {
            
            Country c = countryList.get(i);

            if (input.equals(c.getName().toLowerCase()) || input.equals(c.getCountryCode().toLowerCase())) {
                return i;
            }
        }

        return -1;
    }

    // EFFECTS: Prints the game rules and commands
    @Override
    public void introduceGame() {
        System.out.println(
                " ___________________________________________________________________________\n"
                + "|                            Type Countries                                 |\n"
                + "|                          _________________                                |\n"
                + "|                                                                           |\n"
                + "|  RULES:                                                                   |\n"
                + "|     - From the continents you provided, type as many of the country name  |\n"
                + "|       or country codes that you know                                      |\n"
                + "|     - The game ends when you give up or type the name of every country    |\n"
                + "|       in the continents you provided                                      |\n"
                + "|                                                                           |\n"
                + "|                         ___________________                               |\n"
                + "|  CONTROLS:                                                                |\n"
                + "|     - Q: Quit game                                                        |\n"
                + "|     - E: Exit program                                                     |\n"
                + "|___________________________________________________________________________|"
        );
    }

    // EFFECTS: Prints stats at the end of the game
    @Override
    public void endScreen() {
        
        System.out.println();
        System.out.println("You missed the following " + countryList.size() + " countries:");

        ArrayList<String> countryNameList = new ArrayList<String>();

        for (Country c : countryList) {
            countryNameList.add(c.getName());
        }

        Collections.sort(countryNameList);


        int count = 1;
        for (String c : countryNameList) {
            System.out.println(count + ". " + c);
            count++;
        }

        System.out.println(" ____________________________");
        System.out.println("| Final Score: " + score + " out of " + totalCountries + ".  |");
        System.out.println(" ----------------------------");
    }
}