package com.example.gestionressources.repository;

import com.example.gestionressources.entity.Ressource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RessourceRepository extends JpaRepository<Ressource, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire
}