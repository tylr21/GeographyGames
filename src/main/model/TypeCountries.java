package model;

import java.util.ArrayList;
import java.util.Collections;

// Represents the model for the TypeCountries game
public class TypeCountries extends Game {

    private ArrayList<Country> countryList;
    private int totalCountries;
    private int score;


    // EFFECTS: Initializes fields
    public TypeCountries(ArrayList<Country> countryList) {
        this.countryList = countryList;
        this.totalCountries = countryList.size();
        this.score = 0;
    }


    // EFFECTS: Returns string of the game introduction
    @Override
    public String getIntroduceGameString() {
        return    " ___________________________________________________________________________\n"
                + "|                            Type Countries                                 |\n"
                + "|                          _________________                                |\n"
                + "|                                                                           |\n"
                + "|  RULES:                                                                   |\n"
                + "|     - From the continents you provided, type as many of the country name  |\n"
                + "|       or country codes that you know                                      |\n"
                + "|     - The game ends when you give up or type the name of every country    |\n"
                + "|       in the continents you provided                                      |\n"
                + "|                                                                           |\n"
                + "|                         ___________________                               |\n"
                + "|  CONTROLS:                                                                |\n"
                + "|     - Q: Quit game                                                        |\n"
                + "|     - E: Exit program                                                     |\n"
                + "|___________________________________________________________________________|\n"
                + "Begin typing!";
    }

    // EFFECTS: Returns string of stats at the end of the game
    @Override
    public String getEndScreen() {
        
        ArrayList<String> missed = new ArrayList<String>();

        for (Country c : countryList) {
            missed.add(c.getName());
        }

        Collections.sort(missed);

        int count = 1;

        String missedString = "";
        for (String c : missed) {
            missedString += "\n" + count + ". " + c;
            count++;
        }


        return "\nYou missed the following " + countryList.size() + " countries:" + missedString 
            + "\n ____________________________\n| Final Score: " + score + " out of " + totalCountries + ".  |\n"
            + " ----------------------------";
    }

    // MODIFIES: this
    // EFFECTS: Removes guess from list of countries if it exists. Returns feedback string. 
    public String manageGuess(String guess) {
        int countryIndex = getIndexOfCountry(guess);

        if (countryIndex == -1) {
            return "Not a valid country, please try again.\n";
        } else {
            score++;
            countryList.remove(countryIndex);
            return "Score: " + score + " / " + totalCountries + ".\n";
        }
    }

    // EFFECTS: Returns the index of the country with countryName in countryList. -1 if not found
    public int getIndexOfCountry(String name) {
        for (int i = 0; i < countryList.size(); i++) {
            
            Country c = countryList.get(i);

            if (name.equalsIgnoreCase(c.getName()) || name.equalsIgnoreCase(c.getCountryCode().toLowerCase())) {
                return i;
            }
        } 

        return -1; // No country found
    }
    

    // EFECTS: Returns true if the user has guessed all countries
    public Boolean gameOver() {
        return score >= totalCountries;
    }


    // The following methods are all getters
    public ArrayList<Country> getCountryList() {
        return countryList;
    }



    public int getTotalCountries() {
        return totalCountries;
    }



    public int getScore() {
        return score;
    }
}