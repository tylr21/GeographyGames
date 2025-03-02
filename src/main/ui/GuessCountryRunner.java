package ui;


import java.util.ArrayList;

import model.Country;
import model.GuessCountry;

// Represents the UI of the GuessCountry game
public class GuessCountryRunner extends GameUI {

    private GuessCountry game;

    // EFFECTS: Introduces game, initializes fields, and runs game
    public GuessCountryRunner(ArrayList<Country> countryList) {
        this.game = new GuessCountry(countryList);
        runGame();
    }


    // EFFECTS: Runs the country guesser game
    @Override
    public void runGame() {

        System.out.println(game.getIntroduceGameString());

        while (true) {

            System.out.println("-----------------------");
            System.out.println(game.getCountryStats());
            System.out.print("Guess: ");

            String guess = getUserInput();
            if (guess.equals("q") || guess.equals("e")) {
                manageExits(guess);
                break;
            } else {
                System.out.println(game.manageGuess(guess));
            }

            if (game.gameOver()) {
                System.out.println("There are no countries left.");
                printEndScreen();
                keyToContinue();
                break;
            }
        }
    }

    // EFFECTS: Shows end of game stats and continues back to main menu
    public void printEndScreen() {
        System.out.println();
        System.out.println(game.getEndScreen());
    }
}
