package ui;

import java.util.ArrayList;

import model.Country;
import model.HigherLowerPop;

// Represents the higher/lower game with population
public class HLPopulationRunner extends GameUI {

    private HigherLowerPop game;

    // EFFECTS: Introduces and runs game
    public HLPopulationRunner(ArrayList<Country> countryList) {
        game = new HigherLowerPop(countryList);
        System.out.println(game.getIntroduceGameString());
        runGame();
    }

    // MODIFIES: this
    // EFFECTS: Runs the higher/lower game with population
    @Override
    public void runGame() {

        while (true) {

            System.out.println(game.getCurrentStats());

            String userGuess = getUserInput();

            if (userGuess.equals("q") || userGuess.equals("e")) {
                manageExits(userGuess);
                break;
            } else {
                System.out.println(game.manageUserGuess(userGuess));
            }

            if (game.getGameOver()) {
                if (game.getGameWon()) {
                    System.out.println(game.gameWonString());
                } else {
                    printEndScreen();
                }
                keyToContinue();
                break;
            }
        }
    }

    
    @Override
    public void printEndScreen() {
        System.out.println("\n" + game.getEndScreen());
    }
}
