package com.example.gestionressources.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Classe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClasse;

    private String nomClasse;
    private String niveauClasse;

    @OneToMany(mappedBy = "classe")
    private List<Etudiant> etudiants;

    @ManyToMany(mappedBy = "classes")
    private List<Cours> cours;

    // Getters & Setters
    public Long getIdClasse() { return idClasse; }
    public void setIdClasse(Long idClasse) { this.idClasse = idClasse; }

    public String getNomClasse() { return nomClasse; }
    public void setNomClasse(String nomClasse) { this.nomClasse = nomClasse; }

    public String getNiveauClasse() { return niveauClasse; }
    public void setNiveauClasse(String niveauClasse) { this.niveauClasse = niveauClasse; }

    public List<Etudiant> getEtudiants() { return etudiants; }
    public void setEtudiants(List<Etudiant> etudiants) { this.etudiants = etudiants; }

    public List<Cours> getCours() { return cours; }
    public void setCours(List<Cours> cours) { this.cours = cours; }
}