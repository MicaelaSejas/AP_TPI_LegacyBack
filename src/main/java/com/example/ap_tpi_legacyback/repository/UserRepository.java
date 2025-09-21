package com.example.ap_tpi_legacyback.repository;

import com.example.ap_tpi_legacyback.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {}
