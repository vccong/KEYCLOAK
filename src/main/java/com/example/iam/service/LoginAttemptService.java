package com.example.iam.service;

import com.example.iam.config.ApplicationProperties;
import com.example.iam.domain.User;
import com.example.iam.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginAttemptService {

    private final UserRepository userRepository;
    private final ApplicationProperties app;

    public void onFailed(User user) {
        int attempts = user.getFailedLoginAttempts() + 1;
        user.setFailedLoginAttempts(attempts);

        if (attempts >= app.getMaxLoginAttempts()) {
            user.setAccountLocked(true);
        }

        userRepository.save(user);
    }

    public void onSuccess(User user) {
        user.setFailedLoginAttempts(0);
        user.setAccountLocked(false);
        userRepository.save(user);
    }
}
