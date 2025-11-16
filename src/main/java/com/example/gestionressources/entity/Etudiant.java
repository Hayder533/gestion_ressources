package com.example.gestionressources.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Etudiant extends Utilisateur {
    private String niveau;

    @ManyToOne
    private Classe classe;

    @OneToMany(mappedBy = "etudiant")
    private List<Resultat> resultats;

    // Getters & Setters
    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }

    public Classe getClasse() { return classe; }
    public void setClasse(Classe classe) { this.classe = classe; }

    public List<Resultat> getResultats() { return resultats; }
    public void setResultats(List<Resultat> resultats) { this.resultats = resultats; }
}