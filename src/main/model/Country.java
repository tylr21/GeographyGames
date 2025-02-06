package model;


/* Represents a country with 
 * - a name
 * - its ISO 3166 A-2 country code
 * - the continent it is in, the country's population
 * - its size in square km.   
 */ 
public class Country {
    private String name;
    private String countryCode;
    private String continent;
    private int population;
    private int size;


    /*
     * REQUIRES: name has non-zero length
     *           countryCode has a length of 2
     *           continent is one of: "North America", "South America", "Europe", "Africa", "Asia", "Oceania"
     *           population is >= 0
     *           size is > 0
     * EFFECTS: this.name is set to name
     *          this.countryCode is set to countryCode
     *          this.continent is set to continent
     *          this.population is set to population
     *          this.size is set to size
     */
    public Country(String name, String countryCode, String continent, int population, int size) {
        this.name = name;
        this.countryCode = countryCode;
        this.continent = continent;
        this.population = population;
        this.size = size; 
    }



    // The following methods are all getters. They return the field that follows "get" in their method name. 

    public String getName() {
        return name;
    }

    public String getCountryCode() {
        return countryCode;
    }
    
    public String getContinent() {
        return continent;
    }
    
    public int getPopulation() {
        return population;
    }

    public int getSize() {
        return size;
    }
}
