package com.example.listcity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import android.util.Log;


class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd(){
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException(){
        CityList citylist = mockCityList();

        City city = new City("Yellowknife", "Northwest Territories");
        citylist.add(city);

        assertThrows(IllegalArgumentException.class, () -> {
            citylist.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList citylist = mockCityList();

        assertEquals(0, mockCity().compareTo(citylist.getCities().get(0)));
        City city = new City("Charlottetown", "Prince Edward Island");
        citylist.add(city);

        assertEquals(0, city.compareTo(citylist.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(citylist.getCities().get(1)));
    }

    @Test
    void testDelete(){
        CityList citylist = mockCityList();

        City city = new City("Charlottetown", "Prince Edward Island");
        citylist.add(city);

        assertTrue(citylist.delete(city));

        //Tests if the city was removed as it should throw an error.
        assertThrows(IllegalArgumentException.class,() -> {citylist.delete(city);});
    }

    @Test
    void testCountcity(){
        CityList citylist = mockCityList();

        assertEquals(1,citylist.countCities());

        City city = new City("Charlottetown", "Prince Edward Island");
        citylist.add(city);

        assertEquals(2,citylist.countCities());

        citylist.add(new City("Saskatoon", "Saskatchewan"));
        assertEquals(3,citylist.countCities());

    }

    @Test
    void testHasCity(){
        CityList citylist = mockCityList();

        City city = new City("Charlottetown", "Prince Edward Island");
        citylist.add(city);

        assertTrue(citylist.hasCity(city));
    }

}