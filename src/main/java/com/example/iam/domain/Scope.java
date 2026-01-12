package com.example.iam.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "scopes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Scope {

    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    private String description;
}
