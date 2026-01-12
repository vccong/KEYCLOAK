package com.example.iam.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "permissions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Permission {

    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name="resource_id")
    private Resource resource;

    private String action; // e.g., read, write, delete

    private String description;
}
