package com.example.gestionressources.repository;

import com.example.gestionressources.entity.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire
}