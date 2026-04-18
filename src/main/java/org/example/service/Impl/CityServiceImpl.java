package org.example.service.Impl;

import org.example.entity.City;
import org.example.repository.CityRepository;
import org.example.repository.Impl.CityRepositoryImpl;
import org.example.service.CityService;

import java.util.List;

public class CityServiceImpl implements CityService {
    CityRepository cityRepository = new CityRepositoryImpl();

    @Override
    public void saveCity(City city) {
        cityRepository.saveCity(city);
        System.out.println("city is saved");
    }

    @Override
    public City findById(Long id) {
        return cityRepository.findById(id);
    }

    @Override
    public List<City> findAll() {
        return cityRepository.findAll();
    }

    @Override
    public void updateCity(Long id, City city) {
        cityRepository.updateCity(id, city);
        System.out.println("city is updated");
    }

    @Override
    public void deleteCity(Long id) {
        cityRepository.deleteCity(id);
        System.out.println("city is deleted");
    }

    @Override
    public List<City> findByCountry(String country) {
        return cityRepository.findByCountry(country);
    }

    @Override
    public List<City> findByPopulationGreaterThan(long population) {
        return cityRepository.findByPopulationGreaterThan(population);
    }

    @Override
    public List<City> findByNameContains(String keyword) {
        return cityRepository.findByNameContains(keyword);
    }
}
