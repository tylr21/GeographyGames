package ui;

import java.util.ArrayList;

import model.Country;
import model.TypeCountries;

// Represents the country typing game
public class TypeCountriesRunner extends GameUI {

    private TypeCountries game;

    // EFFECTS: Introduces game, initializes totalCountries & countryList, and runs game
    public TypeCountriesRunner(ArrayList<Country> countryList) {
        game = new TypeCountries(countryList);
        printGameIntroduction();
        runGame();
    }

    // MODIFIES: this
    // EFFECTS: Runs the country typing game
    @Override
    public void runGame() {

        while (true) {

            String userGuess = getUserInput();

            if (userGuess.equals("q") || userGuess.equals("e")) {
                manageExits(userGuess);
                break;
            } else {
                System.out.println(game.manageGuess(userGuess));
            }

            if (game.gameOver()) {
                System.out.println("You have named all " + game.getTotalCountries() + " countries! Well done!");
                keyToContinue();
                break;
            }
        }
    }

    @Override
    public void printEndScreen() {
        System.out.println(game.getEndScreen());
        System.out.println();
    }

    public void printGameIntroduction() {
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
                + "|___________________________________________________________________________|\n"
                + "Begin typing!");
    }
}