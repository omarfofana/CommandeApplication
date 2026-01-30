package com.polytech.commandes.CommandesApplication.service;

import com.polytech.commandes.CommandesApplication.entity.Client;
import com.polytech.commandes.CommandesApplication.exception.NotFoundException;
import com.polytech.commandes.CommandesApplication.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client creer(Client client) {
        return clientRepository.save(client);
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public Client findById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client introuvable"));
    }
}
