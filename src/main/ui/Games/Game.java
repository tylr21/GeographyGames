package ui.Games;

import java.util.ArrayList;

import model.Country;

// Abstract class for game
public abstract class Game {

    // EFFECTS: Runs the game
    public abstract void runGame(ArrayList<Country> countryList);


    // EFFECTS: Introduces the game & rules
    public abstract void introduceGame();

    // EFFECTS: Returns what is typed by the user
    public String getUserInput() {
        return "";
    }
}
