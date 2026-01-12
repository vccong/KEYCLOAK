package com.example.iam.auth.dto;

import lombok.Data;

@Data
public class LogoutRequest {
    private String sessionId;
}
