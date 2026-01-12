package com.example.iam.service;

import com.example.iam.domain.User;
import com.example.iam.domain.UserSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserService userService;
    private final LoginAttemptService loginAttemptService;
    private final OtpService otpService;
    private final PolicyService policyService;
    private final TokenService tokenService;
    private final SessionService sessionService;

    public AuthResult authenticateUsernamePassword(String username, String password) throws Exception {
        User user = userService.findByUsername(username);

        if (!user.isEnabled()) throw new RuntimeException("User disabled");
        if (user.isAccountLocked()) throw new RuntimeException("Account locked");

        if (!user.getPassword().equals(password)) {
            loginAttemptService.onFailed(user);
            throw new RuntimeException("Invalid credentials");
        }

        loginAttemptService.onSuccess(user);

        boolean mfaRequired = policyService.isMfaRequired(user);

        if (!mfaRequired) {
            UserSession session = sessionService.create(user);
            String accessToken = tokenService.issue(session);
            tokenService.issueRefreshToken(session);
            return new AuthResult(accessToken, false);
        }

        String otp = otpService.generateRandomOtp();
        otpService.generate(user.getId(), otp);
        log.info("========> OTP: {}", otp );
        // TODO: gửi OTP qua email/SMS
        return new AuthResult(null, true);
    }

    public String verifyOtp(String username, String otp) throws Exception {
        User user = userService.findByUsername(username);
        otpService.verify(user.getId(), otp);

        UserSession session = sessionService.create(user);
        tokenService.issueRefreshToken(session);
        return tokenService.issue(session);
    }

    @lombok.Data
    @lombok.AllArgsConstructor
    public static class AuthResult {
        private String accessToken;
        private boolean mfaRequired;
    }
}
