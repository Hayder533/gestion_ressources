package com.example.gestionressources.controller;

import com.example.gestionressources.entity.Quizz;
import com.example.gestionressources.service.QuizzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzs")
public class QuizzController {

    @Autowired
    private QuizzService quizzService;

    @GetMapping
    public List<Quizz> getAllQuizzs() {
        return quizzService.getAllQuizzs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Quizz> getQuizzById(@PathVariable Long id) {
        Quizz quizz = quizzService.getQuizzById(id);
        if (quizz == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(quizz);
    }

    @PostMapping
    public Quizz createQuizz(@RequestBody Quizz quizz) {
        return quizzService.saveQuizz(quizz);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Quizz> updateQuizz(@PathVariable Long id, @RequestBody Quizz quizz) {
        if (quizzService.getQuizzById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        quizz.setIdQuizz(id);
        Quizz updated = quizzService.saveQuizz(quizz);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuizz(@PathVariable Long id) {
        quizzService.deleteQuizz(id);
        return ResponseEntity.noContent().build();
    }
}