package com.example.gestionressources.repository;

import com.example.gestionressources.entity.Resultat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResultatRepository extends JpaRepository<Resultat, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire
}