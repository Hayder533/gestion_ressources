package com.example.gestionressources.repository;

import com.example.gestionressources.entity.Administrateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdministrateurRepository extends JpaRepository<Administrateur, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire
}