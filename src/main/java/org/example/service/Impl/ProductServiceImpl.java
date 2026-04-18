package org.example.service.Impl;

import org.example.entity.Product;
import org.example.repository.ProductRepository;
import org.example.repository.Impl.ProductRepositoryImpl;
import org.example.service.ProductService;

import java.util.List;

public class ProductServiceImpl implements ProductService {
    ProductRepository productRepository = new ProductRepositoryImpl();


    @Override
    public void saveProduct(Product product) {
        productRepository.saveProduct(product);
        System.out.println("product saved");
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.getProductById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.getAllProducts();
    }

    @Override
    public void updateProduct(Long id, Product product) {
        productRepository.updateProduct(id,product);
        System.out.println("product updated");
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteProduct(id);
        System.out.println("product deleted");
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.getProductsByCategory(category);
    }

    @Override
    public List<Product> getProductsByPriceGreaterThan(double price) {
        return productRepository.getProductsByPriceGreaterThan(price);
    }
}
