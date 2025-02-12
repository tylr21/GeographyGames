package ui;

import java.util.ArrayList;

import model.Country;

// Guess country game
public class GuessCountry extends Game {

    // EFFECTS: Introduces and runs game
    public GuessCountry(ArrayList<Country> countryList) {
    }


    // EFFECTS: Runs the country guesser game
    @Override
    public void runGame() {
    }

    // EFFECTS: Prints the game rules and commands
    @Override
    public void introduceGame() {
        System.out.println(
            "____________________________________________________________________________" +
            "|                            Guess Country                                  |" +
            "|                          _________________                                |" +
            "|                                                                           |" +
            "|  RULES:                                                                   |" +
            "|     - You will be given a countries continent, landmass, and population   |" +
            "|     - Guess which country it is by typing its name/country code           |" +
            "|                                                                           |" +
            "|                         ___________________                               |" +
            "|  CONTROLS:                                                                |" +
            "|     - Q: Quit game                                                        |" +
            "|     - E: Exit program                                                     |" +
            "|                                                                           |" +
            "_____________________________________________________________________________"
        );
    }

    @Override
    public void endScreen(int score) {
    }
    
}
