package com.example.iam.repository;

import com.example.iam.domain.Scope;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScopeRepository extends JpaRepository<Scope, String> {
}
