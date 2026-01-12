package com.example.iam.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "audit_events")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditEvent {

    @Id
    private String id;

    private String eventType;

    private String userId;

    private String details;

    private Instant timestamp = Instant.now();
}
