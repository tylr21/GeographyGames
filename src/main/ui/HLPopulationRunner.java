package ui;

import java.util.ArrayList;

import model.Country;

// Represents the higher/lower game with population
public class HLPopulationRunner extends GameUI {

    private ArrayList<Country> countryList;
    private int score;
    private int totalCountries;
    private Country currentCountry;
    private Country previousCountry;

    // EFFECTS: Introduces and runs game
    public HLPopulationRunner(ArrayList<Country> countryList) {
        this.countryList = countryList;
        this.score = 0;
        this.totalCountries = countryList.size();
        this.previousCountry = countryList.get(0);
        this.currentCountry = countryList.get(1);
        countryList.remove(0);


        introduceGame();
        runGame();
    }

    // MODIFIES: this
    // EFFECTS: Runs the higher/lower game with population
    @Override
    public void runGame() {

        while (true) {

            System.out.println("----------------------------\nGiven: "
                    + previousCountry.getName() + " - " + addCommas(previousCountry.getPopulation()));
            System.out.println("Guess: " + currentCountry.getName());



            String userGuess = getUserInput().toLowerCase();
            
            Boolean higher = currentCountry.getPopulation() >= previousCountry.getPopulation();

            if (userGuess.equals("q") || userGuess.equals("e")) {
                manageExits(userGuess);
                break;
            } else if ((userGuess.equals("h") && higher) || (userGuess.equals("l") && !higher)) {

                printCorrect();

                if (score == totalCountries - 1) {
                    winGame();
                    break;
                }
                nextFields();

            } else if ((userGuess.equals("h") && !higher) || (userGuess.equals("l") && higher)) {
                incorrectGuess();
                break;
            } else {
                System.out.println("Not a command, please try again.");
            }
        }
    }

    // EFFECTS: Prints the game rules and commands
    @Override
    public void introduceGame() {
        System.out.println(
                    "___________________________________________________________________________\n"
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
                + "|" + centerPad("Final Score:  " + score + " / " + (totalCountries - 1), 34) + "|\n"
                + "|                                  |\n"
                + "|                                  |\n"
                + "|__________________________________|");
    }
    

    // EFFECTS: Prints out that the user won and calls endScreen
    public void winGame() {
        System.out.println("-----------------------------------------");
        System.out.println("Correctly guessed all countries, you win!");
        System.out.println("-----------------------------------------");
        endScreen();
        keyToContinue();
    }

    // EFFECTS: Prints that the guess was correct and increments score
    public void printCorrect() {
        score++;

        System.out.println();
        System.out.println("Correct! " 
                    + currentCountry.getName() 
                    + " has a population of: " 
                    + addCommas(currentCountry.getPopulation()));
        System.out.println("Score: " + score);
    }

    // EFFECTS: Updates currentCountry/previousCountry to get the next set of countries
    public void nextFields() {
        currentCountry = countryList.get(1);
        previousCountry = countryList.get(0);
        countryList.remove(0);
    }

    // EFFECTS: prints that the guess was incorrect and continues to endscreen
    public void incorrectGuess() {
        System.out.println("Incorrect. Game over.");
        endScreen();
        keyToContinue();
    }
}
