package com.polytech.commandes.CommandesApplication.controller;

import com.polytech.commandes.CommandesApplication.entity.Commande;
import com.polytech.commandes.CommandesApplication.service.CommandeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/commandes")
@Tag(name = "Commandes", description = "Gestion des commandes clients")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @Operation(
            summary = "Création d'une commande",
            description = "Crée une commande avec ses lignes et calcule le total"
    )
    @PostMapping
    public Commande creerCommande(@RequestBody Commande commande) {
        return commandeService.creerCommande(commande);
    }

    @Operation(
            summary = "Validation d'une commande",
            description = "Valide la commande et met à jour le stock des produits"
    )
    @PostMapping("/{id}/valider")
    public Commande validerCommande(@PathVariable Long id) {
        return commandeService.validerCommande(id);
    }
}
