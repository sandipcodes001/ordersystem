package com.cashinvoice.ordersystem.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.cashinvoice.ordersystem.model.AppUser;

@Service
public class UserService {

    private final Map<String, AppUser> users = new HashMap<>();

    public UserService() {
        users.put("admin", new AppUser("admin", "admin123", "ROLE_ADMIN"));
        users.put("user1", new AppUser("user1", "user1", "ROLE_USER"));
        users.put("user2", new AppUser("user2", "user2", "ROLE_USER"));
    }

    public AppUser findByUsername(String username) {
        return users.get(username);
    }
}