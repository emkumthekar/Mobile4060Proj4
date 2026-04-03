package edu.cs.uga.project4;

public class Country {
    private long id;
    private String countryName;
    private String capitalName;
    private String continentName;

    public Country() {
        this.id = -1;
        this.countryName = null;
        this.capitalName = null;
        this.continentName = null;
    }

    public Country(String countryName, String capitalName, String continentName) {
        this.id = -1;
        this.countryName = countryName;
        this.capitalName = capitalName;
        this.continentName = continentName;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getCountryName() {
        return countryName;
    }
    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }
    public String getCapitalName() {
        return capitalName;
    }
    public void setCapitalName(String capitalName) {
        this.capitalName = capitalName;
    }
    public String getContinentName() {
        return continentName;
    }
    public void setContinentName(String continentName) {
        this.continentName = continentName;
    }
}