package com.example.iam.auth.controller;

import com.example.iam.service.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class LogoutController {

    private final SessionService sessionService;

    @PostMapping("/logout/{userId}")
    public void logout(@PathVariable String userId) {
        sessionService.invalidate(userId);
    }
}
