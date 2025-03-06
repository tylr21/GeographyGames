package model;

import java.util.ArrayList;

// Represents the model for the HigherLowerPop game
public class HigherLowerPop extends Game implements HigherLower {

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
    public HigherLowerPop(ArrayList<Country> countryList) {
        this.countryList = countryList;
        this.score = 0;
        this.totalCountries = countryList.size();
        this.gameOver = false;
        this.gameWon = false;

        this.currentIndex = 0;

        this.previousCountry = countryList.get(currentIndex);
        this.currentCountry = countryList.get(currentIndex + 1);
    }

    // EFFECTS: Returns string of the game introduction
    @Override
    public String getIntroduceGameString() {
        return                     
            " ___________________________________________________________________________\n"
            + "|                      Higher/Lower - Population                            |\n"
            + "|                          _________________                                |\n"
            + "|                                                                           |\n"
            + "|  RULES:                                                                   |\n"
            + "|     - 2 countries will be provided. One will have the population shown.   |\n"
            + "|       You will guess whether the 2nd country has Higher (H) or            |\n"
            + "|       Lower (L) population than the given country.                        |\n"
            + "|     - If you are correct, your score is incremented by 1                  |\n"
            + "|     - If you are incorrect, the game ends                                 |\n"
            + "|                                                                           |\n"
            + "|                         ___________________                               |\n"
            + "|  CONTROLS:                                                                |\n"
            + "|     - H: Higher                                                           |\n"
            + "|     - L: Lower                                                            |\n"
            + "|                                                                           |\n"
            + "|     - Q: Quit game                                                        |\n"
            + "|     - E: Exit program                                                     |\n"
            + "|                                                                           |\n"
            + "_____________________________________________________________________________";
    }

    // EFFECTS: Returns string of stats at the end of the game
    @Override
    public String getEndScreen() {
        return 
              " __________________________________\n"
            + "|                                  |\n"
            + "|            GAME OVER             |\n"
            + "|         ---------------          |\n"
            + "|                                  |\n"
            + "|" + centerPad("Final Score: " + score + " / " + (totalCountries - 1), 34) + "|\n"
            + "|                                  |\n"
            + "|                                  |\n"
            + "|__________________________________|";
    }

    // EFFECTS: Returns end screen of the game when won 
    public String gameWonString() {
        return "-----------------------------------------\nCorrectly guessed all countries, you win!\n" 
            + "-----------------------------------------\n" + getEndScreen(); 
    }

    // MODIFIES: this
    // EFFECTS: If guess is corrrect, increments score and goes to next countries. If guess is incorrect, ends game.
    //          If guess is invalid, it returns string saying command is invalid.
    public String manageGuess(String guess) {
        String correctAnswer;

        if (currentCountry.getPopulation() >= previousCountry.getPopulation()) {
            correctAnswer = "h";
        } else {
            correctAnswer = "l";
        }

        if (guess.equalsIgnoreCase(correctAnswer)) {
            score++;
            nextCountries();
            return "Correct! " + previousCountry.getName() + " has a population of: " 
                + addCommas(previousCountry.getPopulation()) + "\nScore: " + score + ".";
        } else if (guess.equalsIgnoreCase("h") || guess.equalsIgnoreCase("l")) { // Incorrect
            gameOver = true;
            return "Incorrect. Game over.";
        } else { // Invalid command
            return "Invalid command, please try again.";
        }
    }
    
    // MODIFIES: this
    // EFFECTS: If no more countries are left, changes gameOver/gameWon to true. Otherwise, it changes previousCountry
    //          and currentCountry to the next countries in countryList
    public void nextCountries() {
        currentIndex++;
        if (currentIndex >= (totalCountries - 1)) {
            gameOver = true;
            gameWon = true;
            previousCountry = countryList.get(currentIndex);
            currentCountry = null;
        } else {
            previousCountry = countryList.get(currentIndex);
            currentCountry = countryList.get(currentIndex + 1);
        }
    }

    // EFFECTS: Returns string of current countries stats
    public String getCurrentStats() {
        return "----------------------------\nGiven: " + previousCountry.getName() + " - " 
            + addCommas(previousCountry.getPopulation()) + "\nGuess: " + currentCountry.getName();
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