package com.example.ap_tpi_legacyback.service;

import com.example.ap_tpi_legacyback.model.Product;
import com.example.ap_tpi_legacyback.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    public Product upsertProduct(Product product) {
        return repo.save(product); // save() = insert if new, update if exists
    }

    public void deleteProduct(String id) {
        repo.deleteById(id);
    }

    public Optional<Product> getProduct(String id) {
        return repo.findById(id);
    }
}
