package model;

import java.util.ArrayList;

// Represents the model for the GuessCountry game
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




    // EFFECTS: Returns end screen stats screen
    @Override
    public String getEndScreen() {
        return    " __________________________________\n"
                + "|                                  |\n"
                + "|            GAME OVER             |\n"
                + "|         ---------------          |\n"
                + "|                                  |\n"
                + "|" + centerPad("Countries Guessed: " + score + " / " + totalCountries, 34) + "|\n"
                + "|                                  |\n"
                + "|" + centerPad("Skips: " + Integer.toString(skips), 34) + "|\n"
                + "|                                  |\n"
                + "|" + centerPad("Mistakes: " + Integer.toString(mistakes), 34) + "|\n"
                + "|                                  |\n"
                + "|__________________________________|";
    }

    // REQUIRES: CurrentCountry != null
    // EFFECTS: Returns string of stats of currentCountry
    public String getCountryStats() {
        String continent = currentCountry.getContinent();
        String population = addCommas(currentCountry.getPopulation());
        String size = addCommas(currentCountry.getSize());
        return "Continent: " + continent + "\nPopulation: " + population + "\nSize: " + size; 
    }

    // MODIFIES: this
    // EFFECTS: increments index. Sets currentCountry to next country in countryList or null if none left
    public void nextCountry() {
        currentIndex++;
        if (currentIndex >= totalCountries) {
            currentCountry = null;
        } else {
            currentCountry = countryList.get(currentIndex);
        }
    }


    // MODIFIES: this
    // EFFECTS: Handles user guess by either skipping country, handling incorrect guess, or handling correct guess
    public String manageGuess(String g) {
        
        String feedback;

        if (g.equalsIgnoreCase(currentCountry.getName()) || g.equalsIgnoreCase(currentCountry.getCountryCode())) {
            score++;
            feedback = "\nCorrect! Current score: " + score + ".";
            nextCountry();
        } else if (g.equalsIgnoreCase("s")) {
            skips++;
            feedback = "\nThat country was " + currentCountry.getName() + ".";
            nextCountry();
        } else { // Incorrect guess
            mistakes++;
            feedback = "\nIncorrect. Try again.";
        }

        return feedback;
    }

    // EFFECTS: Return true if there are no countries left to be guessed
    public Boolean gameOver() {
        return currentCountry == null;
    }



    // Following functions are getters, only used for testing
    public ArrayList<Country> getCountryList() {
        return countryList;
    }

    public int getScore() {
        return score;
    }

    public int getMistakes() {
        return mistakes;
    }

    public int getSkips() {
        return skips;
    }

    public int getTotalCountries() {
        return totalCountries;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public Country getCurrentCountry() {
        return currentCountry;
    }

}
