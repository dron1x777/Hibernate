package org.example.repository.Impl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Product;
import org.example.repository.ProductRepository;

import java.util.List;

public class ProductRepositoryImpl implements ProductRepository {
    private final EntityManager entityManager = HibernateConfig.getEntityManager();

    @Override
    public void saveProduct(Product product) {
        entityManager.getTransaction().begin();
        entityManager.persist(product);
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @Override
    public Product getProductById(Long id) {
        entityManager.getTransaction().begin();
        Product product = entityManager.find(Product.class, id);
        entityManager.getTransaction().commit();
        entityManager.close();
        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        entityManager.getTransaction().begin();
        List<Product> cities = entityManager.createQuery("select c from Product c", Product.class).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return cities;
    }

    @Override
    public void updateProduct(Long id, Product product) {
        entityManager.getTransaction().begin();
        Product product1 = entityManager.find(Product.class,id);
        product1.setPrice(product.getPrice());
        product1.setName(product.getName());
        product1.setCategory(product.getCategory());
        product1.setDuration(product.getDuration());
        entityManager.merge(product1);
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @Override
    public void deleteProduct(Long id) {
        entityManager.getTransaction().begin();
        entityManager.remove(entityManager.find(Product.class,id));
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        entityManager.getTransaction().begin();
        List<Product> cities = entityManager.createQuery("select c from Product c where c.category = :category", Product.class).setParameter("category", category).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return cities;
    }

    @Override
    public List<Product> getProductsByPriceGreaterThan(double price) {
        entityManager.getTransaction().begin();
        List<Product> cities = entityManager.createQuery("select c from Product c where c.price > :price", Product.class).setParameter("price", price).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return cities;
    }
}
