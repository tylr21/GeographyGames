package model;

import java.util.ArrayList;

public class GuessCountry extends Game {
    private ArrayList<Country> countryList;
    private int score;
    private int mistakes;
    private int skips;
    private int totalCountries;
    private int currentIndex;
    private Country currentCountry;

    public GuessCountry(ArrayList<Country> countryList) {
        this.countryList = countryList;
        this.score = 0;
        this.mistakes = 0;
        this.skips = 0;
        this.totalCountries = countryList.size();
        this.currentIndex = 0;
        this.currentCountry = countryList.get(0);
    }

    // EFFECTS: Returns string of the game introduction
    @Override
    public String getIntroduceGameString() {
        return null;
    }


    // EFFECTS: Returns end screen stats screen
    @Override
    public String getEndScreen() {
        return null;
    }

    // REQUIRES: CurrentCountry != null
    // EFFECTS: Returns string of stats of currentCountry
    public String getCountryStats() {
        return null;
    }

    // MODIFIES: this
    // EFFECTS: increments index. Sets currentCountry to next country in countryList or null if none left
    public void nextCountry() {
    }


    // MODIFIES: this
    // EFFECTS: Handles user guess by either skipping country, handling incorrect guess, or handling correct guess
    public String manageGuess(String guess) {
        return null;
    }

    // EFFECTS: Return true if there are no countries left to be guessed
    public Boolean gameOver() {
        return false;
    }



    // Following functions are getters, only used for testing
    public ArrayList<Country> getCountryList() {
        return null;
    }

    public int getScore() {
        return 0;
    }

    public int getMistakes() {
        return 0;
    }

    public int getSkips() {
        return 0;
    }

    public int getTotalCountries() {
        return 0;
    }

    public int getCurrentIndex() {
        return 0;
    }

    public Country getCurrentCountry() {
        return null;
    }

}
