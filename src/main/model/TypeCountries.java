package model;

import java.util.ArrayList;
import java.util.Collections;

public class TypeCountries extends Game {

    private ArrayList<Country> countryList;
    private int totalCountries;
    private int score;


    // EFFECTS: Initializes fields
    public TypeCountries(ArrayList<Country> countryList) {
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

    // MODIFIES: this
    // EFFECTS: Removes guess from list of countries if it exists. Returns feedback string. 
    public String manageGuess(String guess) {
        return null;
    }

    // EFFECTS: Returns the index of the country with countryName in countryList. -1 if not found
    public int getIndexOfCountry(String countryName) {
        return 0;
    }
    

    // EFECTS: Returns true if the user has guessed all countries
    public Boolean gameOver() {
        return false;
    }


    // The following methods are all getters
    public ArrayList<Country> getCountryList() {
        return null;
    }



    public int getTotalCountries() {
        return 0;
    }



    public int getScore() {
        return 0;
    }
}