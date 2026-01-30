package com.polytech.commandes.CommandesApplication.repository;

import com.polytech.commandes.CommandesApplication.entity.LigneCommande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LigneCommandeRepository extends JpaRepository<LigneCommande, Long> {

}
