package ui;

import java.util.*;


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
    public abstract void endScreen();


    // REQUIRES: Command is one of "q" or "e"
    // EFFECTS: Ends game and prints stats or exits program
    public void manageExits(String command) {
        if (command.equals("q")) {
            endScreen();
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

    // EFFECTS: Given a number, returns a string of that number with commas
    public String addCommas(int n) {
        return String.format("%,d", n);
    }

        // EFFECTS: Returns the given string centered between spaces to fill up totalSpace
        public String centerPad(String s, int totalSpace) {
            int padding =  totalSpace - s.length();
            String padChar = " ";
    
            
            if (padding <= 0) {
                return s;
            } else {
                if (padding % 2 == 0) {
                    return padChar.repeat(padding / 2) + s + padChar.repeat(padding / 2);
                } else {
                    return padChar.repeat(padding / 2) + s + padChar.repeat(padding / 2 + 1);
                }
            }
        }
}
