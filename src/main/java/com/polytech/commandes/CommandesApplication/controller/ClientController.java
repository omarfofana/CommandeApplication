package com.polytech.commandes.CommandesApplication.controller;

import com.polytech.commandes.CommandesApplication.entity.Client;
import com.polytech.commandes.CommandesApplication.repository.ClientRepository;
import com.polytech.commandes.CommandesApplication.service.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@Tag(name = "Clients", description = "Gestion des clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @Operation(
            summary = "Liste des clients",
            description = "Retourne la liste de tous les clients"
    )
    @GetMapping
    public List<Client> getAllClients() {
        return clientService.findAll();
    }

    @Operation(
            summary = "Création d'un client",
            description = "Ajoute un nouveau client"
    )
    @PostMapping
    public Client createClient(@RequestBody Client client) {
        return clientService.creer(client);
    }
}
