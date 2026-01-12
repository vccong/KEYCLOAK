package com.example.iam.service;

import com.example.iam.domain.User;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationService {

    public boolean hasRole(User user, String role) {
        return user.getRoles().stream()
                .anyMatch(r -> r.getName().equals(role));
    }
}
