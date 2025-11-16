package com.example.gestionressources.repository;

import com.example.gestionressources.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire
}