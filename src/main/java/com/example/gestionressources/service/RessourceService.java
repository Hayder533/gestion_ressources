package com.example.gestionressources.service;

import com.example.gestionressources.entity.Ressource;
import com.example.gestionressources.repository.RessourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RessourceService {

    @Autowired
    private RessourceRepository ressourceRepository;

    public List<Ressource> getAllRessources() {
        return ressourceRepository.findAll();
    }

    public Ressource getRessourceById(Long id) {
        return ressourceRepository.findById(id).orElse(null);
    }

    public Ressource saveRessource(Ressource ressource) {
        return ressourceRepository.save(ressource);
    }

    public void deleteRessource(Long id) {
        ressourceRepository.deleteById(id);
    }
}