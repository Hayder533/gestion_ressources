package com.example.gestionressources.service;

import com.example.gestionressources.entity.Examen;
import com.example.gestionressources.repository.ExamenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamenService {

    @Autowired
    private ExamenRepository examenRepository;

    public List<Examen> getAllExamens() {
        return examenRepository.findAll();
    }

    public Examen getExamenById(Long id) {
        return examenRepository.findById(id).orElse(null);
    }

    public Examen saveExamen(Examen examen) {
        return examenRepository.save(examen);
    }

    public void deleteExamen(Long id) {
        examenRepository.deleteById(id);
    }
}