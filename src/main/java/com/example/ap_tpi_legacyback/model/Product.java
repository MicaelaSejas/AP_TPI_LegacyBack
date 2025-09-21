package com.example.ap_tpi_legacyback.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {
    @Id
    private String id;

    private String name;
    private String description;
    private Float price;
    private Integer stock;
}
