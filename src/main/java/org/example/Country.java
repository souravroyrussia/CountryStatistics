
package org.example;

public class Country {

    private String countryName;
    private String subregion;
    private String region;
    private Long internetUsers;
    private Long population;

    // Constructor
    public Country(String countryName, String subregion,
                   String region, Long internetUsers,
                   Long population) {

        this.countryName = countryName;
        this.subregion = subregion;
        this.region = region;
        this.internetUsers = internetUsers;
        this.population = population;
    }

    // Getters
    public String getCountryName() {
        return countryName;
    }

    public String getSubregion() {
        return subregion;
    }

    public String getRegion() {
        return region;
    }

    public Long getInternetUsers() {
        return internetUsers;
    }

    public Long getPopulation() {
        return population;
    }

    // Internet penetration percentage
    public double getInternetPercentage() {
        if (population == 0) {
            return 0;
        }

        return (internetUsers * 100.0) / population;
    }

    @Override
    public String toString() {
        return "Country: " + countryName +
                ", Subregion: " + subregion +
                ", Region: " + region +
                ", Internet Users: " + internetUsers +
                ", Population: " + population;
    }
}
