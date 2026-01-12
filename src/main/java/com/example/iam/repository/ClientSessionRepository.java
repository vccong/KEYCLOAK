package com.example.iam.repository;

import com.example.iam.domain.ClientSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientSessionRepository extends JpaRepository<ClientSession, String> {
    List<ClientSession> findByClientId(String clientId);
}
