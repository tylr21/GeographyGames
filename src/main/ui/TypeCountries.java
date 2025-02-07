package ui;

import java.util.ArrayList;

import model.Country;

// Represents the country typing game
public class TypeCountries extends Game {

    // EFFECTS: Calls the runGame method
    public TypeCountries(ArrayList<Country> countryList) {
    }


    // EFFECTS: Runs the country typing game
    @Override
    public void runGame(ArrayList<Country> countryList) {
    }

    // EFFECTS: Prints the game rules and commands
    @Override
    public void introduceGame() {
        System.out.println(
            "____________________________________________________________________________" +
            "|                            Type Countries                                 |" +
            "|                          _________________                                |" +
            "|                                                                           |" +
            "|  RULES:                                                                   |" +
            "|     - From the continents you provided, type as many of the country name  |" +
            "|       or country codes that you know                                      |" +
            "|     - The game ends when you give up or type the name of every country    |" +
            "|       in the continents you provided                                      |" +
            "|                                                                           |" +
            "|                         ___________________                               |" +
            "|  CONTROLS:                                                                |" +
            "|     - Q: Quit game                                                        |" +
            "|     - E: Exit program                                                     |" +
            "|                                                                           |" +
            "_____________________________________________________________________________"
        );
    }
}
