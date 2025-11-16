package com.example.gestionressources.controller;

import com.example.gestionressources.entity.Resultat;
import com.example.gestionressources.service.ResultatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resultats")
public class ResultatController {

    @Autowired
    private ResultatService resultatService;

    @GetMapping
    public List<Resultat> getAllResultats() {
        return resultatService.getAllResultats();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resultat> getResultatById(@PathVariable Long id) {
        Resultat resultat = resultatService.getResultatById(id);
        if (resultat == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resultat);
    }

    @PostMapping
    public Resultat createResultat(@RequestBody Resultat resultat) {
        return resultatService.saveResultat(resultat);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resultat> updateResultat(@PathVariable Long id, @RequestBody Resultat resultat) {
        if (resultatService.getResultatById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        resultat.setIdResultat(id);
        Resultat updated = resultatService.saveResultat(resultat);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResultat(@PathVariable Long id) {
        resultatService.deleteResultat(id);
        return ResponseEntity.noContent().build();
    }
}