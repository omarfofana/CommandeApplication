package com.polytech.commandes.CommandesApplication.repository;

import com.polytech.commandes.CommandesApplication.entity.Commande;
import com.polytech.commandes.CommandesApplication.entity.StatutCommande;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> findByStatus(StatutCommande status);
}
