package ui;


/*
 * Represents a menu. Built in method to get user input but each subclass 
 * requires implementation of run, printMenu, and handleUserInput
 */
public abstract class Menu {
    
    // EFFECTS: Prints out the menu
    public abstract void printMenu();

    // EFFECTS: Takes user to according menu based on the input
    public abstract void handleUserInput(String input);

    // EFFECTS: Returns the users input
    public String getUserInput() {
        return "";
    }
}
