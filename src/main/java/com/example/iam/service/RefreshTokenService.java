package com.example.iam.service;

import com.example.iam.config.JwtConfig;
import com.example.iam.domain.RefreshToken;
import com.example.iam.domain.UserSession;
import com.example.iam.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository repo;
    private final JwtConfig jwtConfig;

    public RefreshToken create(UserSession session) {
        RefreshToken token = RefreshToken.builder()
                .id(UUID.randomUUID().toString())
                .userSession(session)
                .issuedAt(Instant.now())
                .expiredAt(Instant.now().plusMillis(jwtConfig.getRefreshTokenExpirationMs()))
                .revoked(false)
                .build();
        return repo.save(token);
    }

    public UserSession verify(String tokenId) {
        RefreshToken token = repo.findById(tokenId)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        if (token.isRevoked() || token.getExpiredAt().isBefore(Instant.now())
                || !token.getUserSession().isActive()) {
            token.setRevoked(true);
            repo.save(token);
            throw new RuntimeException("Refresh token expired or revoked");
        }

        return token.getUserSession();
    }

    public void revoke(UserSession session) {
        List<RefreshToken> tokens = repo.findByUserSession(session);
        tokens.forEach(t -> {
            t.setRevoked(true);
            repo.save(t);
        });
    }
}
