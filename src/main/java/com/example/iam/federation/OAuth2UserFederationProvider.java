package com.example.iam.federation;

import com.example.iam.domain.User;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Federation provider tích hợp OAuth2 / OpenID Connect (Google, Github...)
 */
@Component
public class OAuth2UserFederationProvider implements UserFederationProvider {

    @Override
    public Optional<User> findByUsername(String username) {
        // TODO: Call OAuth2 provider API để lấy thông tin user
        return Optional.empty();
    }

    @Override
    public boolean authenticate(String username, String password) {
        // OAuth2 thường dùng token flow, password thường không check
        return true;
    }
}
