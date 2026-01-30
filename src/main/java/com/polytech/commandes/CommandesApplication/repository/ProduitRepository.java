package com.polytech.commandes.CommandesApplication.repository;
import com.polytech.commandes.CommandesApplication.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    List<Produit> findByStockGreaterThan(Integer stock);
}