package com.polytech.commandes.CommandesApplication.controller;

import com.polytech.commandes.CommandesApplication.entity.Produit;
import com.polytech.commandes.CommandesApplication.service.ProduitService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
@Tag(name = "Produits", description = "Gestion des produits")
public class ProduitController {

    private final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @Operation(
            summary = "Liste des produits",
            description = "Retourne la liste de tous les produits disponibles"
    )
    @GetMapping
    public List<Produit> getAllProduits() {
        return produitService.findAll();
    }

    @Operation(
            summary = "Création d'un produit",
            description = "Ajoute un nouveau produit avec un stock initial"
    )
    @PostMapping
    public Produit createProduit(@RequestBody Produit produit) {
        return produitService.creer(produit);
    }
}