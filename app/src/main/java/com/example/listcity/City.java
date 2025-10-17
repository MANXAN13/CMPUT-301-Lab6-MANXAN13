package com.example.listcity;

/**
 * This is a class that holds the Name of a city and its province.
 */
public class City implements Comparable{
    private String city;
    private String province;
    /**
     * This is a class that defines a City
     * @param city the name of the city as a string
     * @param province the name of the province for the city as a string
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }


    /**
     * @return the set City String for the object
     *
     */
    public String getCityName() {
        return city;
    }

    /**
     *
     * @return The province string for the city class
     */
    public String getProvinceName() {
        return province;
    }

    @Override
    public int compareTo(Object o){
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

}
