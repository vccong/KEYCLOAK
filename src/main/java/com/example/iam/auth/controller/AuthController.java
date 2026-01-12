package com.example.iam.auth.controller;

import com.example.iam.auth.dto.*;
import com.example.iam.domain.UserSession;
import com.example.iam.service.AuthenticationService;
import com.example.iam.service.RefreshTokenService;
import com.example.iam.service.SessionService;
import com.example.iam.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;
    private final RefreshTokenService refreshTokenService;
    private final TokenService tokenService;
    private final SessionService sessionService;

    // 1️⃣ Login username + password
    @PostMapping("/login")
    public Object login(@RequestBody LoginRequest request) throws Exception {

        AuthenticationService.AuthResult result =
                authenticationService.authenticateUsernamePassword(
                        request.getUsername(),
                        request.getPassword()
                );

        if (result.isMfaRequired()) {
            // Nếu policy yêu cầu OTP
            return new MfaResponse("MFA_REQUIRED");
        }

        // Nếu không yêu cầu OTP
        return new LoginResponse(result.getAccessToken());
    }

    // 2️⃣ Verify OTP
    @PostMapping("/verify-otp")
    public LoginResponse verifyOtp(@RequestBody VerifyOtpRequest request) throws Exception {
        String accessToken = authenticationService.verifyOtp(request.getUsername(), request.getOtp());
        return new LoginResponse(accessToken);
    }

    // 3️⃣ Refresh token
    @PostMapping("/refresh-token")
    public LoginResponse refreshToken(@RequestBody RefreshTokenRequest request) throws Exception {
        // Verify refresh token, lấy UserSession
        var session = refreshTokenService.verify(request.getRefreshToken());

        // Issue access token mới qua TokenService
        String newAccessToken = tokenService.issue(session);

        return new LoginResponse(newAccessToken);
    }

    // 4️⃣ Logout
    @PostMapping("/logout")
    public void logout(@RequestBody LogoutRequest request) {
        // 1️⃣ Lấy UserSession từ sessionId
        UserSession session = sessionService.findById(request.getSessionId());

        // 2️⃣ Revoke tất cả refresh token liên quan
        refreshTokenService.revoke(session);

        // 3️⃣ Vô hiệu hóa session
        sessionService.invalidate(session.getId());
    }

}