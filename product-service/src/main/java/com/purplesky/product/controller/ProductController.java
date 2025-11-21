package com.purplesky.product.controller;

import com.purplesky.product.model.Product;
import com.purplesky.product.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) { this.service = service; }

    @GetMapping public List<Product> getAllProducts() { return service.getAllProducts(); }
    @GetMapping("/{id}") public Product getProductById(@PathVariable Long id) { return service.getProductById(id); }
    @GetMapping("/category/{category}") public List<Product> getProductsByCategory(@PathVariable String category) { return service.getProductsByCategory(category); }
    @PostMapping public Product createProduct(@RequestBody Product product) { return service.saveProduct(product); }
    @PutMapping("/{id}") public Product updateProduct(@PathVariable Long id, @RequestBody Product product) { product.setId(id); return service.saveProduct(product); }
    @DeleteMapping("/{id}") public void deleteProduct(@PathVariable Long id) { service.deleteProduct(id); }
}