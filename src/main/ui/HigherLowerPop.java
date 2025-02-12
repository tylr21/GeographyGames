package ui;

import java.util.ArrayList;

import model.Country;

// Represents the higher/lower game with population
public class HigherLowerPop extends Game {

    // EFFECTS: Introduces and runs game
    public HigherLowerPop(ArrayList<Country> countryList) {
    }

    // EFFECTS: Runs the higher/lower game with population
    @Override
    public void runGame() {
    }

    // EFFECTS: Prints the game rules and commands
    @Override
    public void introduceGame() {
        System.out.println(
            "____________________________________________________________________________" +
            "|                      Higher/Lower - Population                            |" +
            "|                          _________________                                |" +
            "|                                                                           |" +
            "|  RULES:                                                                   |" +
            "|     - 2 countries will be provided, type the name or country code         |" +
            "|       of the country you think has the higher population                  |" +
            "|     - If you are correct, your score is incremented by 1                  |" +
            "|     - If you are incorrect, the game ends                                 |" +
            "|                                                                           |" +
            "|                         ___________________                               |" +
            "|  CONTROLS:                                                                |" +
            "|     - Q: Quit game                                                        |" +
            "|     - E: Exit program                                                     |" +
            "|                                                                           |" +
            "_____________________________________________________________________________"
        );
    }

    // EFFECTS: Prints stats at the end of the game
    @Override
    public void endScreen() {
    }
    


}
