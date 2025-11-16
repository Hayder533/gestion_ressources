package com.example.gestionressources.repository;

import com.example.gestionressources.entity.Quizz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizzRepository extends JpaRepository<Quizz, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire
}