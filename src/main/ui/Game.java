package ui;

import java.util.*;

import model.Country;

// Abstract class for game
public abstract class Game {

    // EFFECTS: Runs the game
    public abstract void runGame();


    // EFFECTS: Introduces the game & rules
    public abstract void introduceGame();

    // EFFECTS: Returns what is typed by the user
    public String getUserInput() {
        Scanner obj = new Scanner(System.in);
        return obj.nextLine();
    }

    // EFFECTS: Prints stats at the end of the game
    public abstract void endScreen(int score);
}
