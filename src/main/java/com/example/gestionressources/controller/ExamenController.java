package com.example.gestionressources.controller;

import com.example.gestionressources.entity.Examen;
import com.example.gestionressources.service.ExamenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/examens")
public class ExamenController {

    @Autowired
    private ExamenService examenService;

    @GetMapping
    public List<Examen> getAllExamens() {
        return examenService.getAllExamens();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Examen> getExamenById(@PathVariable Long id) {
        Examen examen = examenService.getExamenById(id);
        if (examen == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(examen);
    }

    @PostMapping
    public Examen createExamen(@RequestBody Examen examen) {
        return examenService.saveExamen(examen);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Examen> updateExamen(@PathVariable Long id, @RequestBody Examen examen) {
        if (examenService.getExamenById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        examen.setIdExamen(id);
        Examen updated = examenService.saveExamen(examen);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExamen(@PathVariable Long id) {
        examenService.deleteExamen(id);
        return ResponseEntity.noContent().build();
    }
}