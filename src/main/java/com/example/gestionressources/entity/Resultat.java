package com.example.gestionressources.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Resultat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idResultat;

    private Double noteEvaluation;

    @Temporal(TemporalType.DATE)
    private Date dateEvaluation;

    @ManyToOne
    private Etudiant etudiant;

    @ManyToOne
    private Examen examen;

    // Getters & Setters
    public Long getIdResultat() { return idResultat; }
    public void setIdResultat(Long idResultat) { this.idResultat = idResultat; }

    public Double getNoteEvaluation() { return noteEvaluation; }
    public void setNoteEvaluation(Double noteEvaluation) { this.noteEvaluation = noteEvaluation; }

    public Date getDateEvaluation() { return dateEvaluation; }
    public void setDateEvaluation(Date dateEvaluation) { this.dateEvaluation = dateEvaluation; }

    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }

    public Examen getExamen() { return examen; }
    public void setExamen(Examen examen) { this.examen = examen; }
}