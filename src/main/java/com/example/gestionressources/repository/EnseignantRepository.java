package com.example.gestionressources.repository;

import com.example.gestionressources.entity.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire
}