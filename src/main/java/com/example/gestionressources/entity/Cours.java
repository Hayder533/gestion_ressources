package com.example.gestionressources.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCours;

    private String titre;
    private String description;
    private String type;

    @ManyToOne
    private Enseignant enseignant;

    @ManyToMany
    @JoinTable(
            name = "cours_classe",
            joinColumns = @JoinColumn(name = "id_cours"),
            inverseJoinColumns = @JoinColumn(name = "id_classe")
    )
    private List<Classe> classes;

    // Getters & Setters
    public Long getIdCours() { return idCours; }
    public void setIdCours(Long idCours) { this.idCours = idCours; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Enseignant getEnseignant() { return enseignant; }
    public void setEnseignant(Enseignant enseignant) { this.enseignant = enseignant; }

    public List<Classe> getClasses() { return classes; }
    public void setClasses(List<Classe> classes) { this.classes = classes; }
}