package com.example.iam.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "user_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserSession {

    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    private Instant createdAt = Instant.now();

    private Instant expiredAt;

    private boolean active = true;
}
