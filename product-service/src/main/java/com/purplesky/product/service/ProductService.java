package com.purplesky.product.service;

import com.purplesky.product.model.Product;
import com.purplesky.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAllProducts() { return repo.findAll(); }
    public Product getProductById(Long id) { return repo.findById(id).orElse(null); }
    public List<Product> getProductsByCategory(String category) { return repo.findByCategory(category); }
    public Product saveProduct(Product product) { return repo.save(product); }
    public void deleteProduct(Long id) { repo.deleteById(id); }
}