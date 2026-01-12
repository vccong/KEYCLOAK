package com.example.iam.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Response khi step 1 yêu cầu MFA
 */
@Data
@AllArgsConstructor
public class MfaResponse {
    private String status;
}
