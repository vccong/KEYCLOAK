package com.example.iam.service;

import com.example.iam.config.ApplicationProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final RedisTemplate<String, Object> redis;
    private final ApplicationProperties app;

    /**
     * Generate OTP và lưu Redis với TTL
     */
    public void generate(String userId, String otp) {
        redis.opsForValue().set(
                "otp:" + userId,
                otp,
                app.getOtpExpiration().toMillis(),
                TimeUnit.MILLISECONDS
        );
    }

    /**
     * Random OTP 6 chữ số
     */
    public String generateRandomOtp() {
        int number = new Random().nextInt(900000) + 100000; // 100000-999999
        return String.valueOf(number);
    }

    /**
     * Verify OTP, xóa Redis nếu đúng
     */
    public void verify(String userId, String otp) {
        Object stored = redis.opsForValue().get("otp:" + userId);
        if (stored == null || !stored.equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }
        redis.delete("otp:" + userId);
    }
}
