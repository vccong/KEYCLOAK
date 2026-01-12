package com.example.iam.service;

import com.example.iam.config.JwtConfig;
import com.example.iam.domain.UserSession;
import com.example.iam.domain.RefreshToken;
import com.example.iam.key.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final JwtTokenProvider jwt;
    private final JwtConfig jwtConfig;
    private final RefreshTokenService refreshTokenService;

    // Tạo access token dựa trên session
    public String issue(UserSession session) throws Exception {
        var user = session.getUser();
        var roles = user.getRoles().stream()
                .map(r -> r.getName())
                .toList();

        Map<String, Object> claims = Map.of(
                "userId", user.getId(),
                "username", user.getUsername(),
                "roles", roles,
                "sessionId", session.getId()
        );

        return jwt.generateToken(user.getId(), claims, jwtConfig.getAccessTokenExpirationMs());
    }

    // Tạo refresh token gắn với session
    public RefreshToken issueRefreshToken(UserSession session) {
        return refreshTokenService.create(session);
    }
}
