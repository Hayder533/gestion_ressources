package com.example.gestionressources.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Enseignant extends Utilisateur {
    private String specialite;

    @OneToMany(mappedBy = "enseignant")
    private List<Cours> cours;

    // Getters & Setters
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public List<Cours> getCours() { return cours; }
    public void setCours(List<Cours> cours) { this.cours = cours; }
}