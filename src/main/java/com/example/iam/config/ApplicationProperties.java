package com.example.iam.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
@ConfigurationProperties(prefix = "app")
public class ApplicationProperties {

    @Min(1)
    private int maxLoginAttempts;

    @NotNull
    private Duration accountLockDuration;

    @NotNull
    private Duration otpExpiration;

    @NotNull
    private Duration sessionTimeout;

    @Min(1)
    private int keyRotationDays;

    public int getMaxLoginAttempts() {
        return maxLoginAttempts;
    }

    public void setMaxLoginAttempts(int maxLoginAttempts) {
        this.maxLoginAttempts = maxLoginAttempts;
    }

    public Duration getAccountLockDuration() {
        return accountLockDuration;
    }

    public void setAccountLockDuration(Duration accountLockDuration) {
        this.accountLockDuration = accountLockDuration;
    }

    public Duration getOtpExpiration() {
        return otpExpiration;
    }

    public void setOtpExpiration(Duration otpExpiration) {
        this.otpExpiration = otpExpiration;
    }

    public Duration getSessionTimeout() {
        return sessionTimeout;
    }

    public void setSessionTimeout(Duration sessionTimeout) {
        this.sessionTimeout = sessionTimeout;
    }

    public int getKeyRotationDays() {
        return keyRotationDays;
    }

    public void setKeyRotationDays(int keyRotationDays) {
        this.keyRotationDays = keyRotationDays;
    }
}
