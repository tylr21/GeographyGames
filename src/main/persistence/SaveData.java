package persistence;

import java.io.IOException;
import java.util.ArrayList;

import model.Country;

// Manages saving user data
public class SaveData {
    
    private ArrayList<Country> addedCountries;
    private ArrayList<String> removedCountries;


    // REQUIRES: choice is one of: "a", "r", "b"
    // EFFECTS: Initializes fields and calls manageChoice with choice
    public SaveData(ArrayList<Country> addedCountries, ArrayList<String> removedCountries, String choice) throws IOException {
        this.addedCountries = addedCountries;
        this.removedCountries = removedCountries;
        manageChoice(choice);
    }

    // EFFECTS: Returns the menu string
    public static String saveOptionsString() {
        return    " __________________________________\n"
                + "|            SAVE MENU             |\n"
                + "|           ___________            |\n"
                + "|                                  |\n"
                + "|    'A' - Save added countries    |\n"
                + "|    'R' - Save removed countries  |\n"
                + "|    'B' - Save both               |\n"
                + "|__________________________________|";
    }


    // REQUIRES: c is one of: "a", "r", "b"
    // EFFECTS: Calls save method depending on given string
    public void manageChoice(String c) throws IOException {
        if (c.equals("a")) {
            saveAdded();
        } else if (c.equals("r")) {
            saveRemoved();
        } else {
            saveAdded();
            saveRemoved();
        }
    }

    // MODIFIES: addedCountries.json
    // EFFECTS: Writes addedCountries to addedCountries.json file
    public void saveAdded() throws IOException {
        JsonFileWriter.writeCountryListToFile("data\\addedCountries.json", addedCountries);
    }

    // MODIFIES: removedCountries.json
    // EFFECTS: Writes removedCountries to removedCountries.json file
    public void saveRemoved() throws IOException {
        JsonFileWriter.writeStringListToFile("data\\removedCountries.json", removedCountries);
    }


}
