package com.example.iam.federation;

import com.example.iam.domain.User;

import java.util.Optional;

/**
 * Interface chung cho tất cả provider federation.
 * Giống như Keycloak UserFederationProvider.
 */
public interface UserFederationProvider {

    /**
     * Tìm user từ nguồn federation theo username
     */
    Optional<User> findByUsername(String username);

    /**
     * Authenticate user từ nguồn federation
     */
    boolean authenticate(String username, String password);
}
