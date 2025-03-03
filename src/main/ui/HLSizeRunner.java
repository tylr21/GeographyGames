package ui;

import java.util.ArrayList;

import model.Country;
import model.HigherLowerSize;

// Represents the higher/lower game with country size
public class HLSizeRunner extends GameUI {

    HigherLowerSize game;
    
    // EFFECTS: Introduces and runs game
    public HLSizeRunner(ArrayList<Country> countryList) {
        game = new HigherLowerSize(countryList);
        System.out.println(game.getIntroduceGameString());
        runGame();
    }

    // EFFECTS: Runs the higher/lower game with size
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
