package persistence;

import java.io.IOException;
import java.util.ArrayList;

import model.Country;
import model.Event;
import model.EventLog;

// Manages saving user data
public class SaveData {
    
    private ArrayList<Country> addedCountries;
    private ArrayList<String> removedCountries;


    // REQUIRES: choice is one of: "a", "r", "b"
    // EFFECTS: Initializes fields and calls manageChoice with choice
    public SaveData(ArrayList<Country> added, ArrayList<String> removed, String choice) throws IOException {
        this.addedCountries = added;
        this.removedCountries = removed;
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
            EventLog.getInstance().logEvent(new Event("Saved " + addedCountries.size() + " added countries."));
        } else if (c.equals("r")) {
            saveRemoved();
            EventLog.getInstance().logEvent(new Event("Saved " + removedCountries.size() + " removed countries."));
        } else {
            saveAdded();
            saveRemoved();
            EventLog.getInstance().logEvent(new Event("Saved " + addedCountries.size() + " added countries and "
                                                      + removedCountries.size() + " removed countries."));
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
