package org.example.repository;


import org.example.entity.City;

import java.util.List;

public interface CityRepository {
    void saveCity(City city);
    City findById(Long id);
    List<City> findAll();
    void updateCity(Long id, City city);
    void deleteCity(Long id);
    List<City> findByCountry(String country);
    List<City> findByPopulationGreaterThan(long population);
    List<City> findByNameContains(String keyword);
}
