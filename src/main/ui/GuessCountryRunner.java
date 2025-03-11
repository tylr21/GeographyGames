package ui;


import java.util.ArrayList;

import model.Country;
import model.GuessCountry;

// Represents the UI of the GuessCountry game
public class GuessCountryRunner extends GameUI {

    private GuessCountry game;

    // EFFECTS: Initializes field and runs game
    public GuessCountryRunner(ArrayList<Country> countryList) {
        this.game = new GuessCountry(countryList);
        runGame();
    }


    // EFFECTS: Runs the country guesser game
    @Override
    public void runGame() {

        printGameIntroduction();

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

    // EFFECTS: Returns string of the game introduction
    public void printGameIntroduction() {
        System.out.println(
                  " ___________________________________________________________________________\n"
                + "|                            Guess Country                                  |\n"
                + "|                          _________________                                |\n"
                + "|                                                                           |\n"
                + "|  RULES:                                                                   |\n"
                + "|     - You will be given a countries continent, landmass (km^2), and       |\n"
                + "|       population                                                          |\n"
                + "|     - Guess which country it is by typing its name/country code           |\n"
                + "|                                                                           |\n"
                + "|                         ___________________                               |\n"
                + "|  CONTROLS:                                                                |\n"
                + "|     - S: Skip country                                                     |\n"
                + "|     - Q: Quit game                                                        |\n"
                + "|     - E: Exit program                                                     |\n"
                + "|                                                                           |\n"
                + "_____________________________________________________________________________");
    }





    // EFFECTS: Shows end of game stats and continues back to main menu
    public void printEndScreen() {
        System.out.println();
        System.out.println(game.getEndScreen());
    }
}
