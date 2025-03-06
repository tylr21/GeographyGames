package model;

import java.util.ArrayList;

// Represents the interface for both higher/lower games
public interface HigherLower {

    // EFFECTS: Returns string of the game introduction
    public String getIntroduceGameString();

    // EFFECTS: Returns string of stats at the end of the game
    public String getEndScreen();

    // EFFECTS: Returns end screen of the game when won 
    public String gameWonString();

    // MODIFIES: this
    // EFFECTS: If guess is corrrect, increments score and goes to next countries. If guess is incorrect, ends game.
    //          If guess is invalid, it returns string saying command is invalid.
    public String manageGuess(String guess);

    // MODIFIES: this
    // EFFECTS: If no more countries are left, changes gameOver/gameWon to true. Otherwise, it changes previousCountry
    //          and currentCountry to the next countries in countryList
    public void nextCountries();

    // EFFECTS: Returns string of current countries stats
    public String getCurrentStats();


    // The following are getters
    public ArrayList<Country> getCountryList();

    public int getScore();

    public int getTotalCountries();

    public Country getPreviousCountry();

    public Country getCurrentCountry();

    public int getCurrentIndex();

    public Boolean getGameOver();

    public Boolean getGameWon();
}
