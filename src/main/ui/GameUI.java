package ui;

import java.util.*;


// Abstract class for game
public abstract class GameUI {

    // EFFECTS: Runs the game
    public abstract void runGame();

    // EFFECTS: Returns what is typed by the user
    public String getUserInput() {
        Scanner obj = new Scanner(System.in);
        return obj.nextLine();
    }


    // REQUIRES: Command is one of "q" or "e"
    // EFFECTS: Ends game and prints stats or exits program
    public void manageExits(String command) {
        if (command.equals("q")) {
            printEndScreen();
            keyToContinue();
        } else {
            System.exit(0);
        }
    }

    // EFFECTS: Waits for user to press key before continuing code
    public void keyToContinue() {
        System.out.print("Press any key to continue: ");
        getUserInput();
    }

    public abstract void printEndScreen();

}
