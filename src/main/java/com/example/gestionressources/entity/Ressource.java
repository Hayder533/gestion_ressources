package com.example.gestionressources.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Ressource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRessource;

    private String titre;
    private String description;
    private String type;

    @Temporal(TemporalType.DATE)
    private Date dateAjout;

    @ManyToOne
    private Enseignant enseignant;

    // Getters & Setters
    public Long getIdRessource() { return idRessource; }
    public void setIdRessource(Long idRessource) { this.idRessource = idRessource; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Date getDateAjout() { return dateAjout; }
    public void setDateAjout(Date dateAjout) { this.dateAjout = dateAjout; }

    public Enseignant getEnseignant() { return enseignant; }
    public void setEnseignant(Enseignant enseignant) { this.enseignant = enseignant; }
}