package ui;

import java.util.ArrayList;

import model.Country;
import model.HigherLower;
import model.HigherLowerPop;
import model.HigherLowerSize;

// Represents the higher/lower game with country size
public class HLRunner extends GameUI {

    private HigherLower game;

    // EFFECTS: Introduces and runs game
    public HLRunner(ArrayList<Country> countryList, String gameChoice) {
        if (gameChoice.equals("Population")) {
            game = new HigherLowerPop(countryList);
            printPopGameIntroduction();
        } else {
            game = new HigherLowerSize(countryList);
            printSizeGameIntroduction();
        }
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


    public void printPopGameIntroduction() {
        System.out.println(
                " ___________________________________________________________________________\n"
                + "|                      Higher/Lower - Population                            |\n"
                + "|                          _________________                                |\n"
                + "|                                                                           |\n"
                + "|  RULES:                                                                   |\n"
                + "|     - 2 countries will be provided. One will have the population shown.   |\n"
                + "|       You will guess whether the 2nd country has Higher (H) or            |\n"
                + "|       Lower (L) population than the given country.                        |\n"
                + "|     - If you are correct, your score is incremented by 1                  |\n"
                + "|     - If you are incorrect, the game ends                                 |\n"
                + "|                                                                           |\n"
                + "|                         ___________________                               |\n"
                + "|  CONTROLS:                                                                |\n"
                + "|     - H: Higher                                                           |\n"
                + "|     - L: Lower                                                            |\n"
                + "|                                                                           |\n"
                + "|     - Q: Quit game                                                        |\n"
                + "|     - E: Exit program                                                     |\n"
                + "|                                                                           |\n"
                + "_____________________________________________________________________________");
    }


    public void printSizeGameIntroduction() {
        System.out.println(
                " ___________________________________________________________________________\n"
                + "|                         Higher/Lower - Size                               |\n"
                + "|                          _________________                                |\n"
                + "|                                                                           |\n"
                + "|  RULES:                                                                   |\n"
                + "|     - 2 countries will be provided. One will have the size (km^2) shown.  |\n"
                + "|       You will guess whether the 2nd country has Higher (H) or            |\n"
                + "|       Lower (L) size than the given country.                              |\n"
                + "|     - If you are correct, your score is incremented by 1                  |\n"
                + "|     - If you are incorrect, the game ends                                 |\n"
                + "|                                                                           |\n"
                + "|                         ___________________                               |\n"
                + "|  CONTROLS:                                                                |\n"
                + "|     - H: Higher                                                           |\n"
                + "|     - L: Lower                                                            |\n"
                + "|                                                                           |\n"
                + "|     - Q: Quit game                                                        |\n"
                + "|     - E: Exit program                                                     |\n"
                + "|                                                                           |\n"
                + "_____________________________________________________________________________");
    }
}
