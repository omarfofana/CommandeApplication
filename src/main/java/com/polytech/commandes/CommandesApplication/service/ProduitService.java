package com.polytech.commandes.CommandesApplication.service;

import com.polytech.commandes.CommandesApplication.entity.Produit;
import com.polytech.commandes.CommandesApplication.exception.NotFoundException;
import com.polytech.commandes.CommandesApplication.repository.ProduitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProduitService {

    private final ProduitRepository produitRepository;

    public ProduitService(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    public Produit creer(Produit produit) {
        return produitRepository.save(produit);
    }

    public List<Produit> findAll() {
        return produitRepository.findAll();
    }

    public Produit findById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produit introuvable"));
    }
}
