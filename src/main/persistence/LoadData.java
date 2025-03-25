package persistence;

import java.util.ArrayList;

import model.Country;
import model.Event;
import model.EventLog;

// Manages loading data
public class LoadData {

    private ArrayList<Country> africa;
    private ArrayList<Country> asia;
    private ArrayList<Country> europe;
    private ArrayList<Country> northAmerica;
    private ArrayList<Country> oceania;
    private ArrayList<Country> southAmerica;

    // Modifies: App
    // EFFECTS: Initializes fields and calls manageChoice with choice
    public LoadData(ArrayList<Country> africa, ArrayList<Country> asia, ArrayList<Country> europe, 
                    ArrayList<Country> northAmerica, ArrayList<Country> oceania, ArrayList<Country> 
                    southAmerica, String choice) {
        
        this.africa = africa;
        this.asia = asia;
        this.europe = europe;
        this.northAmerica = northAmerica;
        this.oceania = oceania;
        this.southAmerica = southAmerica; 

        manageChoice(choice);
    }

    // REQUIRES: Choice is one of: "a", "r", "b"
    // MODIFIES: App
    // EFFECTS: Loads data based on choice
    public void manageChoice(String choice) {

        if (choice.equals("a")) {
            parseAdded();
        } else if (choice.equals("r")) {
            parseRemoved();
        } else {
            parseAdded();
            parseRemoved();
        }
    }

    // MODIFIES: App
    // EFFECTS: Adds countries from addedCountries.json to their respective continents
    public void parseAdded() {
        ArrayList<Country> allAdded = JsonFileReader.getCountriesFromFile("data\\addedCountries.json");


        for (int i = 0; i < allAdded.size(); i++) {
            Country c = allAdded.get(i);

            if (c.getContinent().equals("Africa")) {
                africa.add(c);
            } else if (c.getContinent().equals("Asia")) {
                asia.add(c);
            } else if (c.getContinent().equals("Europe")) {
                europe.add(c);
            } else if (c.getContinent().equals("North America")) {
                northAmerica.add(c);
            } else if (c.getContinent().equals("Oceania")) {
                oceania.add(c);
            } else {
                southAmerica.add(c);
            }
        }

        EventLog.getInstance().logEvent(new Event("Loaded " + allAdded.size() + " added countries."));
    }

    // MODIFIES: App
    // EFFECTS: Removes countries from addedCountries.json from their respective continents
    public void parseRemoved() {
        ArrayList<String> allRemoved = JsonFileReader.getStringsFromFile("data\\removedCountries.json");

        for (int i = 0; i < allRemoved.size(); i++) {
            String removedCountry = allRemoved.get(i);
            Country c = findCountry(removedCountry);
            if (c != null) {
                if (c.getContinent().equals("Africa")) {
                    africa.remove(c);
                } else if (c.getContinent().equals("Asia")) {
                    asia.remove(c);
                } else if (c.getContinent().equals("Europe")) {
                    europe.remove(c);
                } else if (c.getContinent().equals("North America")) {
                    northAmerica.remove(c);
                } else if (c.getContinent().equals("Oceania")) {
                    oceania.remove(c);
                } else {
                    southAmerica.remove(c);
                }
            }
        }

        EventLog.getInstance().logEvent(new Event("Loaded " + allRemoved.size() + " removed countries."));
    }

    // EFFECTS: Returns country object with the same name as countryName
    public Country findCountry(String countryName) {
        ArrayList<Country> allCountries = new ArrayList<Country>();


        allCountries.addAll(africa);
        allCountries.addAll(asia);
        allCountries.addAll(europe);
        allCountries.addAll(northAmerica);
        allCountries.addAll(oceania);
        allCountries.addAll(southAmerica);

        for (Country c : allCountries) {
            if (c.getName().equalsIgnoreCase(countryName)) {
                return c;
            }
        }

        return null;
    } 


    // EFFECTS: Returns the menu string
    public static String loadOptionsString() {
        return    " __________________________________\n"
                + "|            LOAD MENU             |\n"
                + "|           ___________            |\n"
                + "|                                  |\n"
                + "|    'A' - Load added countries    |\n"
                + "|    'R' - Load removed countries  |\n"
                + "|    'B' - Load both               |\n"
                + "|__________________________________|";
    }

    // EFFECTS: Returns a list of the countries in the addedCountries.json file
    public static ArrayList<Country> getAddedCountries() {
        return JsonFileReader.getCountriesFromFile("data\\addedCountries.json");
    }

    // EFFECTS: Returns a list of the strings in the removedCountries.json file
    public static ArrayList<String> getRemovedCountries() {
        return JsonFileReader.getStringsFromFile("data\\removedCountries.json");
    }
}
