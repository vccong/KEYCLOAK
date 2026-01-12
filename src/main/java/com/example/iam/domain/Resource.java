package com.example.iam.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "resources")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resource {

    @Id
    private String id;

    @Column(nullable = false, unique = true)
    private String name;

    private String type;

    private String description;
}
