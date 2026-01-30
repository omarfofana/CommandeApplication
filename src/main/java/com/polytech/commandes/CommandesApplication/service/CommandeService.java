package com.polytech.commandes.CommandesApplication.service;

import com.polytech.commandes.CommandesApplication.entity.*;
import com.polytech.commandes.CommandesApplication.exception.BusinessException;
import com.polytech.commandes.CommandesApplication.exception.NotFoundException;
import com.polytech.commandes.CommandesApplication.repository.CommandeRepository;
import com.polytech.commandes.CommandesApplication.repository.ProduitRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final ProduitRepository produitRepository;

    public CommandeService(CommandeRepository commandeRepository,
                           ProduitRepository produitRepository) {
        this.commandeRepository = commandeRepository;
        this.produitRepository = produitRepository;
    }

    /**
     * Création d'une commande
     * - vérifie le stock
     * - calcule le total
     * - statut CREATED
     */
    public Commande creerCommande(Commande commande) {

        BigDecimal total = BigDecimal.ZERO;

        for (LigneCommande ligne : commande.getLignes()) {

            Produit produit = produitRepository.findById(ligne.getProduit().getId())
                    .orElseThrow(() -> new NotFoundException("Produit introuvable"));

            if (produit.getStock() < ligne.getQuantite()) {
                throw new BusinessException(
                        "Stock insuffisant pour le produit : " + produit.getNom()
                );
            }

            ligne.setPrixUnitaire(produit.getPrix());
            ligne.setCommande(commande);

            total = total.add(
                    produit.getPrix()
                            .multiply(BigDecimal.valueOf(ligne.getQuantite()))
            );
        }

        commande.setDateCommande(LocalDateTime.now());
        commande.setStatus(StatutCommande.CREATED);
        commande.setTotal(total);

        return commandeRepository.save(commande);
    }

    /**
     * Validation de la commande
     * - mise à jour du stock
     * - statut VALIDATED
     */
    public Commande validerCommande(Long id) {

        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Commande introuvable"));

        for (LigneCommande ligne : commande.getLignes()) {
            Produit produit = ligne.getProduit();
            produit.setStock(produit.getStock() - ligne.getQuantite());
            produitRepository.save(produit);
        }

        commande.setStatus(StatutCommande.VALIDATED);
        return commandeRepository.save(commande);
    }
}
