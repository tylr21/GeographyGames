package ui;

import java.util.ArrayList;

import model.Country;
import model.HigherLower;
import model.HigherLowerPop;
import model.HigherLowerSize;

// Represents the higher/lower game with country size
public class HLRunner extends GameUI {

    HigherLower game;

    // EFFECTS: Introduces and runs game
    public HLRunner(ArrayList<Country> countryList, String gameChoice) {
        if (gameChoice.equals("Population")) {
            game = new HigherLowerPop(countryList);
        } else {
            game = new HigherLowerSize(countryList);
        }
        System.out.println(game.getIntroduceGameString());
        runGame();
    }

    // EFFECTS: Runs the higher/lower game with given metric
    @Override
    public void runGame() {



        while (true) {
            
            System.out.println(game.getCurrentStats());
            String userGuess = getUserInput();
            
            if (userGuess.equals("q") || userGuess.equals("e")) {
                manageExits(userGuess);
                break;
            } else {
                System.out.println(game.manageGuess(userGuess));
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
