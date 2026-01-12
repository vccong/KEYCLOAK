package com.example.iam.service;

import com.example.iam.domain.User;
import org.springframework.stereotype.Service;

/**
 * Service quản lý các policy xác thực:
 * - MFA / OTP
 * - Future: Password policy, IP restrictions, device check...
 */
@Service
public class PolicyService {

    /**
     * Kiểm tra user có bắt buộc MFA hay không
     */
    public boolean isMfaRequired(User user) {
        // Ví dụ đơn giản: nếu user có role "ADMIN" thì bắt OTP
        return user.getRoles().stream()
                .anyMatch(role -> role.getName().equalsIgnoreCase("ADMIN"));
    }
}
