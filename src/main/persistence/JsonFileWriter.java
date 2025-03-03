package persistence;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Country;

// Contains functions for writing json files
public class JsonFileWriter {
    

    // REQUIRES: filePath is a valid relative json filePath
    // MODIFIES: given file
    // EFFECTS: Writes the given country list to the given json file
    public static void writeCountryListToFile(String filePath, ArrayList<Country> countryList) throws IOException {
        JSONArray jsonList = new JSONArray();

        for (Country c : countryList) {

            JSONObject country = new JSONObject();

            country.put("name", c.getName());
            country.put("countryCode", c.getCountryCode());
            country.put("continent", c.getContinent());
            country.put("population", c.getPopulation());
            country.put("size", c.getSize());

            jsonList.put(country);
        }


        FileWriter fileWriter = new FileWriter(filePath);
        fileWriter.write(jsonList.toString(4));
        fileWriter.close();
    }
    
    // REQUIRES: filePath is a valid relative json filePath
    // MODIFIES: given file
    // EFFECTS: Writes the given string list to the given json file
    public static void writeStringListToFile(String filePath, ArrayList<String> stringList) throws IOException {
        JSONArray jsonList = new JSONArray(stringList);


        FileWriter fileWriter = new FileWriter(filePath);

        fileWriter.write(jsonList.toString());

        fileWriter.close();

    }
}