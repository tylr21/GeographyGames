package persistence;

import java.io.*;
import java.util.*;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Country;

// Contains functions for reading json files
public class JsonFileReader {
    

    // REQUIRES: filePath is a valid relative path to a json file that contains a list of countries
    // EFFECTS: Reads through given file and returns an ArrayList of countries in that file
    public static ArrayList<Country> getCountriesFromFile(String filePath) {
        
        String jsonString = "";
        
        BufferedReader br;
        try {
            br = new BufferedReader(new FileReader(filePath));
            String currentLine;
            while ((currentLine = br.readLine()) != null) {
                jsonString += currentLine;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }


        JSONArray ja = new JSONArray(jsonString);

        ArrayList<Country> result = new ArrayList<Country>();
        for (int i = 0; i < ja.length(); i++) {
            JSONObject country = ja.getJSONObject(i);

            String name = country.getString("name");
            String countryCode = country.getString("countryCode");
            String continent = country.getString("continent");
            int population = country.getInt("population");
            int size = country.getInt("size");

            result.add(new Country(name, countryCode, continent, population, size));
        }

        return result;
    }
    

    // REQUIRES: filePath is a valid relative path to a json file that contains a list of string
    // EFFECTS: Reads through given file and returns an ArrayList of strings in that file
    public static ArrayList<String> getStringsFromFile(String filePath) {
        
        String jsonString = "";
        
        BufferedReader br;
        try {
            br = new BufferedReader(new FileReader(filePath));
            String currentLine;
            while ((currentLine = br.readLine()) != null) {
                jsonString += currentLine;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        JSONArray ja = new JSONArray(jsonString);

        ArrayList<String> result = new ArrayList<String>();
        for (int i = 0; i < ja.length(); i++) {
            result.add(ja.getString(i));
        }

        return result;
    }
}
