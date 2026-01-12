package com.example.iam.service;

import com.example.iam.domain.Client;
import com.example.iam.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public Client create(Client client) {
        return clientRepository.save(client);
    }

    public Client findByClientId(String clientId) {
        return clientRepository.findByClientId(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));
    }

    public void disable(String clientId) {
        Client client = findByClientId(clientId);
        client.setEnabled(false);
        clientRepository.save(client);
    }
}
