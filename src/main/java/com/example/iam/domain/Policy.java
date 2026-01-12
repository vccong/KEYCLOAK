package com.example.iam.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "policies")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Policy {

    @Id
    private String id;

    private String name;

    private String type; // role-based, attribute-based, custom

    private String expression; // e.g., SpEL or JSON policy
}
