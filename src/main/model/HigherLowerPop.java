package model;

import java.util.ArrayList;

public class HigherLowerPop extends Game {
    
    private ArrayList<Country> countryList;
    private int score;
    private int totalCountries;
    private Country previousCountry;
    private Country currentCountry;
    private int currentIndex;
    private Boolean gameOver;
    private Boolean gameWon;

    // REQUIRES: countryList.size() > 1
    // EFFECTS: Initializes fields
    public HigherLowerPop (ArrayList<Country> countryList) {
    }

    // EFFECTS: Returns string of the game introduction
    @Override
    public String getIntroduceGameString() {
        return null;
    }

    // EFFECTS: Returns string of stats at the end of the game
    @Override
    public String getEndScreen() {
        return null;
    }

    // EFFECTS: Returns end screen of the game when won 
    public String gameWonString() {
        return null;
    }

    // MODIFIES: this
    // EFFECTS: If guess is corrrect, increments score and goes to next countries. If guess is incorrect, ends game.
    //          If guess is invalid, it returns string saying command is invalid.
    public String manageUserGuess(String guess) {
        return null;
    }

    // MODIFIES: this
    // EFFECTS: If no more countries are left, changes gameOver/gameWon to true. Otherwise, it changes previousCountry
    //          and currentCountry to the next countries in countryList
    public void nextCountries() {
        
    }

    // EFFECTS: Returns string of current countries stats
    public String getCurrentStats() {
        return null;
    }


        // The following are getters
        public ArrayList<Country> getCountryList() {
            return countryList;
        }
    
        public int getScore() {
            return score;
        }
    
        public int getTotalCountries() {
            return totalCountries;
        }
    
        public Country getPreviousCountry() {
            return previousCountry;
        }
    
        public Country getCurrentCountry() {
            return currentCountry;
        }
    
        public int getCurrentIndex() {
            return currentIndex;
        }
    
        public Boolean getGameOver() {
            return gameOver;
        }
    
        public Boolean getGameWon() {
            return gameWon;
        }
}
