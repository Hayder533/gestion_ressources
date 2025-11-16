package com.example.gestionressources.repository;

import com.example.gestionressources.entity.Examen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExamenRepository extends JpaRepository<Examen, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire
}