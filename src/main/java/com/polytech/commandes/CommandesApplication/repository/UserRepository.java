package com.polytech.commandes.CommandesApplication.repository;

import com.polytech.commandes.CommandesApplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

}