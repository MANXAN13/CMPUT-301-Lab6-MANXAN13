package com.example.listcity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * Creates the initial state of the object
     * @param citylist The initial data list for the object
     */
    CityList(List<City> citylist){
        cities = citylist;
    }

    /**
     * Creates an empty CityList object.
     */
    CityList(){

    }

    /**
     * Adds a city object to the list if it does not exist already.
     * @param city The candidate city object to be added to this list object.
     */
    public void add(City city){
        if (cities.contains(city)){
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return Return the sorted list
     */
    public List<City> getCities(){
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }


    /***
     * Determines if a city is within the list's content.
     * @return True if a city is within the list, False otherwise.
     */
    public boolean hasCity(City city){
        return cities.contains(city);
    }
}
