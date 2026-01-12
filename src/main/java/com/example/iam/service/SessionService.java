package com.example.iam.service;

import com.example.iam.domain.User;
import com.example.iam.domain.UserSession;
import com.example.iam.repository.UserSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final UserSessionRepository userSessionRepository;

    // Tạo session mới cho user
    public UserSession create(User user) {
        long sessionExpirationMs = 30 * 60 * 1000; // 30 phút, có thể lấy từ config
        UserSession session = UserSession.builder()
                .id(UUID.randomUUID().toString())
                .user(user)
                .createdAt(Instant.now())
                .expiredAt(Instant.now().plusMillis(sessionExpirationMs))
                .active(true)
                .build();
        return userSessionRepository.save(session);
    }

    // Vô hiệu hóa session
    public void invalidate(String sessionId) {
        userSessionRepository.findById(sessionId).ifPresent(session -> {
            session.setActive(false);
            userSessionRepository.save(session);
        });
    }

    // Kiểm tra session còn active không
    public boolean isActive(String sessionId) {
        return userSessionRepository.findById(sessionId)
                .map(UserSession::isActive)
                .orElse(false);
    }

    // Lấy session từ DB (dùng trong logout hoặc refresh token)
    public UserSession findById(String sessionId) {
        return userSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));
    }
}
