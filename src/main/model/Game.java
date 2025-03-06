package model;

// Represents the abstract class for all games
public abstract class Game {
    

    // EFFECTS: Returns string of the game introduction
    public abstract String getIntroduceGameString();

    // EFFECTS: Prints stats at the end of the game
    public abstract String getEndScreen();

    public abstract String manageGuess(String guess);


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

    // EFFECTS: Given a number, returns a string of that number with commas
    public String addCommas(int n) {
        return String.format("%,d", n);
    }
}
