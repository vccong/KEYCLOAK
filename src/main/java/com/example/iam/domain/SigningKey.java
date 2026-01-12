package com.example.iam.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "signing_keys")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SigningKey {

    @Id
    private String id;

    private String keyId;

    @Lob
    private String privateKeyPem;

    @Lob
    private String publicKeyPem;

    private Instant createdAt = Instant.now();

    private boolean active = true;
}
