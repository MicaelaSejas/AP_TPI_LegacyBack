package com.example.ap_tpi_legacyback.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
    @Id
    private String id;

    private String email;
    private String name;
    private String address;
}
