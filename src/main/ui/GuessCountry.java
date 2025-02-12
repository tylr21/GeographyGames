package ui;

import static org.junit.jupiter.api.DynamicTest.stream;

import java.util.ArrayList;

import model.Country;

// Guess country game
public class GuessCountry extends Game {

    private ArrayList<Country> countryList;
    int score;
    int mistakes;
    int skips;
    int totalCountries;

    // EFFECTS: Introduces game, initializes fields, and runs game
    public GuessCountry(ArrayList<Country> countryList) {
        this.countryList = countryList;
        this.score = 0;
        this.mistakes = 0;
        this.skips = 0;
        this.totalCountries = countryList.size();

        introduceGame();
        runGame();
    }


    // EFFECTS: Runs the country guesser game
    @Override
    public void runGame() {

        while (true) {

            Country c = countryList.get(0);

            System.out.println("-----------------------");
            printCountryStats(c);
            System.out.print("Guess: ");

            String guess = getUserInput().toLowerCase();
            if (guess.equals("q") || guess.equals("e")) {
                manageExits(guess, score);
                break;
            } else if (guess.equals(c.getName().toLowerCase()) || guess.equals(c.getCountryCode().toLowerCase())) {
                handleCorrect();
            } else if (guess.equals("s")) {
                handleSkip(c.getName());
            } else {
                System.out.println("Incorrect. Try again.");
                mistakes++;
            }

            if (countryList.size() == 0) {
                endGame();
                break;
            }
        }
    }


    // EFFECTS: Prints the game rules and commands
    @Override
    public void introduceGame() {
        System.out.println(
                  " ___________________________________________________________________________\n"
                + "|                            Guess Country                                  |\n"
                + "|                          _________________                                |\n"
                + "|                                                                           |\n"
                + "|  RULES:                                                                   |\n"
                + "|     - You will be given a countries continent, landmass (km^2), and       |\n"
                + "|       population                                                          |\n"
                + "|     - Guess which country it is by typing its name/country code           |\n"
                + "|                                                                           |\n"
                + "|                         ___________________                               |\n"
                + "|  CONTROLS:                                                                |\n"
                + "|     - S: Skip country                                                     |\n"
                + "|     - Q: Quit game                                                        |\n"
                + "|     - E: Exit program                                                     |\n"
                + "|                                                                           |\n"
                + "_____________________________________________________________________________"
        );
    }

    // EFFECTS: Prints stats at the end of the game
    @Override
    public void endScreen() {

        System.out.println(
                  " __________________________________\n"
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
                + "|__________________________________|");


    }


    // EFFECTS: Prints statistics about a country
    public void printCountryStats(Country country) {
        System.out.println("Continent: " + country.getContinent());
        System.out.println("Population: " + String.format("%,d", country.getPopulation()));
        System.out.println("Landmass: " + String.format("%,d", country.getSize()));
    }
    
    // MODIFIES: this
    // EFFECTS: Increments score, prints current score, and removes current country from countryList
    public void handleCorrect() {
        score++;
        System.out.println("...................................");
        System.out.println(". Correct! Current score: " + score + "       .");
        countryList.remove(0);
        System.out.println("...................................");
    }

    // MODIFIES: this
    // EFFECTS: Increments skips, and removes current country from countryList
    public void handleSkip(String countryName) {
        System.out.println("That country was " + countryName);
        countryList.remove(0);
        skips++;   
    }


    // EFFECTS: Shows end of game stats and continues back to main menu
    public void endGame() {
        System.out.println();
        System.out.println("There are no countries left.");
        System.out.println();
        endScreen();
        keyToContinue();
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
