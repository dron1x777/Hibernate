package org.example.repository.Impl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.City;
import org.example.repository.CityRepository;

import java.util.List;

public class CityRepositoryImpl implements CityRepository {
    private final EntityManager entityManager = HibernateConfig.getEntityManager();

    @Override
    public void saveCity(City city) {
        entityManager.getTransaction().begin();
        entityManager.persist(city);
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @Override
    public City findById(Long id) {
        entityManager.getTransaction().begin();
        City city = entityManager.find(City.class, id);
        entityManager.getTransaction().commit();
        entityManager.close();
        return city;
    }

    @Override
    public List<City> findAll() {
        entityManager.getTransaction().begin();
        List<City> cities = entityManager.createQuery("select c from City c", City.class).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return cities;
    }

    @Override
    public void updateCity(Long id, City city) {
        entityManager.getTransaction().begin();
        City city1 = entityManager.find(City.class,id);
        city1.setCountry(city.getCountry());
        city1.setName(city.getName());
        city1.setPopulation(city.getPopulation());
        entityManager.merge(city1);
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @Override
    public void deleteCity(Long id) {
        entityManager.getTransaction().begin();
        entityManager.remove(entityManager.find(City.class,id));
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @Override
    public List<City> findByCountry(String country) {
        entityManager.getTransaction().begin();
        List<City> cities = entityManager.createQuery("select c from City c where c.country = :country", City.class).setParameter("country", country).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return cities;
    }

    @Override
    public List<City> findByPopulationGreaterThan(long population) {
        entityManager.getTransaction().begin();
        List<City> cities = entityManager.createQuery("select c from City c where c.population > :population", City.class).setParameter("population", population).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return cities;
    }

    @Override
    public List<City> findByNameContains(String keyword) {
        entityManager.getTransaction().begin();
        List<City> cities = entityManager.createQuery("select c from City c where c.name like :keyword", City.class).setParameter("keyword", "%" + keyword + "%").getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return cities;
    }
}
