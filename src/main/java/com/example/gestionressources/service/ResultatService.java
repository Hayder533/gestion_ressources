package com.example.gestionressources.service;

import com.example.gestionressources.entity.Resultat;
import com.example.gestionressources.repository.ResultatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultatService {

    @Autowired
    private ResultatRepository resultatRepository;

    public List<Resultat> getAllResultats() {
        return resultatRepository.findAll();
    }

    public Resultat getResultatById(Long id) {
        return resultatRepository.findById(id).orElse(null);
    }

    public Resultat saveResultat(Resultat resultat) {
        return resultatRepository.save(resultat);
    }

    public void deleteResultat(Long id) {
        resultatRepository.deleteById(id);
    }
}