package com.example.gestionressources.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Quizz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idQuizz;

    private String titre;
    private String description;
    private Boolean isPublic;

    @ManyToOne
    private Enseignant enseignant;

    @OneToMany(mappedBy = "quizz")
    private List<Question> questions;

    // Getters & Setters
    public Long getIdQuizz() { return idQuizz; }
    public void setIdQuizz(Long idQuizz) { this.idQuizz = idQuizz; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getIsPublic() { return isPublic; }
    public void setIsPublic(Boolean isPublic) { this.isPublic = isPublic; }

    public Enseignant getEnseignant() { return enseignant; }
    public void setEnseignant(Enseignant enseignant) { this.enseignant = enseignant; }

    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
}