package com.example.gestionressources.controller;

import com.example.gestionressources.entity.Ressource;
import com.example.gestionressources.service.RessourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ressources")
public class RessourceController {

    @Autowired
    private RessourceService ressourceService;

    @GetMapping
    public List<Ressource> getAllRessources() {
        return ressourceService.getAllRessources();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ressource> getRessourceById(@PathVariable Long id) {
        Ressource ressource = ressourceService.getRessourceById(id);
        if (ressource == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(ressource);
    }

    @PostMapping
    public Ressource createRessource(@RequestBody Ressource ressource) {
        return ressourceService.saveRessource(ressource);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ressource> updateRessource(@PathVariable Long id, @RequestBody Ressource ressource) {
        if (ressourceService.getRessourceById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        ressource.setIdRessource(id);
        Ressource updated = ressourceService.saveRessource(ressource);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRessource(@PathVariable Long id) {
        ressourceService.deleteRessource(id);
        return ResponseEntity.noContent().build();
    }
}