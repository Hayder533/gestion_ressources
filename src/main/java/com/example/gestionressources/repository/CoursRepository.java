package com.example.gestionressources.repository;

import com.example.gestionressources.entity.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire
}