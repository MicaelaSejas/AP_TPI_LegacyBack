package com.example.ap_tpi_legacyback.service;

import com.example.ap_tpi_legacyback.model.User;
import com.example.ap_tpi_legacyback.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository repo;

    public User upsertUser(User user) {
        return repo.save(user); // save() = insert if new, update if exists
    }

    public void deleteUser(String id) {
        repo.deleteById(id);
    }

    public Optional<User> getUser(String id) {
        return repo.findById(id);
    }
}
