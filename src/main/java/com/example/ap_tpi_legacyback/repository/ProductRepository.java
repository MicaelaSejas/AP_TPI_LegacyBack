package com.example.ap_tpi_legacyback.repository;

import com.example.ap_tpi_legacyback.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {}
