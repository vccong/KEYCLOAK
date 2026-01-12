package com.example.iam.federation;

import com.example.iam.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service quản lý tất cả provider federation
 */
@Service
@RequiredArgsConstructor
public class UserFederationService {

    private final List<UserFederationProvider> providers;

    /**
     * Tìm user từ tất cả provider
     */
    public Optional<User> findByUsername(String username) {
        return providers.stream()
                .map(p -> p.findByUsername(username))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .findFirst();
    }

    /**
     * Authenticate user từ tất cả provider
     */
    public boolean authenticate(String username, String password) {
        return providers.stream()
                .anyMatch(p -> p.authenticate(username, password));
    }
}
