package ui;

import java.util.ArrayList;

import model.Country;

// Represents the higher/lower game with country size
public class HigherLowerSize extends Game {

    // EFFECTS: Introduces and runs game
    public HigherLowerSize(ArrayList<Country> countryList) {
    }

    // EFFECTS: Runs the higher/lower game with size
    @Override
    public void runGame() {
    }

    // EFFECTS: Prints the game rules and commands
    @Override
    public void introduceGame() {
        System.out.println(
            "____________________________________________________________________________" +
            "|                         Higher/Lower - Size                               |" +
            "|                          _________________                                |" +
            "|                                                                           |" +
            "|  RULES:                                                                   |" +
            "|     - 2 countries will be provided, type the name or country code         |" +
            "|       of the country you think is physically larger                       |" +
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
