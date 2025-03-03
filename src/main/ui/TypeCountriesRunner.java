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
        System.out.println(game.getIntroduceGameString());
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
}