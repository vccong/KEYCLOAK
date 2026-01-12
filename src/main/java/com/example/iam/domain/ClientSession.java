package com.example.iam.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "client_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientSession {

    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name="client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name="user_session_id")
    private UserSession userSession;

    private Instant createdAt = Instant.now();

    private boolean active = true;
}
