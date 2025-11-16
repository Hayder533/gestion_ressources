package com.example.gestionressources.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idQuestion;

    private String enonce;
    private String reponse;
    private Boolean isCorrecte;

    @ManyToOne
    private Examen examen;

    // Getters & Setters
    public Long getIdQuestion() { return idQuestion; }
    public void setIdQuestion(Long idQuestion) { this.idQuestion = idQuestion; }

    public String getEnonce() { return enonce; }
    public void setEnonce(String enonce) { this.enonce = enonce; }

    public String getReponse() { return reponse; }
    public void setReponse(String reponse) { this.reponse = reponse; }

    public Boolean getIsCorrecte() { return isCorrecte; }
    public void setIsCorrecte(Boolean isCorrecte) { this.isCorrecte = isCorrecte; }

    public Examen getExamen() { return examen; }
    public void setExamen(Examen examen) { this.examen = examen; }
}