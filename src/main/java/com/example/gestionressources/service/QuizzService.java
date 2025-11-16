package com.example.gestionressources.service;

import com.example.gestionressources.entity.Quizz;
import com.example.gestionressources.repository.QuizzRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizzService {

    @Autowired
    private QuizzRepository quizzRepository;

    public List<Quizz> getAllQuizzs() {
        return quizzRepository.findAll();
    }

    public Quizz getQuizzById(Long id) {
        return quizzRepository.findById(id).orElse(null);
    }

    public Quizz saveQuizz(Quizz quizz) {
        return quizzRepository.save(quizz);
    }

    public void deleteQuizz(Long id) {
        quizzRepository.deleteById(id);
    }
}