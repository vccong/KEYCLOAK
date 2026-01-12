package com.example.iam.repository;

import com.example.iam.domain.RefreshToken;
import com.example.iam.domain.UserSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, String> {
    List<RefreshToken> findByUserSession(UserSession session);
}
