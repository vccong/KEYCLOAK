package com.example.iam.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RefreshToken {

    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name="user_session_id")
    private UserSession userSession;

    private Instant issuedAt = Instant.now();

    private Instant expiredAt;

    private boolean revoked = false;
}
