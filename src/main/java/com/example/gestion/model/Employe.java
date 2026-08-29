package com.example.gestion.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employe")
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codeemp")
    private Long codeemp;

    @Column(name = "nom", nullable = false, length = 100)
    private String nom;

    @Column(name = "prenom", nullable = false, length = 100)
    private String prenom;

    @Column(name = "poste", nullable = false, length = 100)
    private String poste;

    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Affecter> affectations = new ArrayList<>();

    public Employe() {
    }

    public Employe(String nom, String prenom, String poste) {
        this.nom = nom;
        this.prenom = prenom;
        this.poste = poste;
    }

    public Long getCodeemp() {
        return codeemp;
    }

    public void setCodeemp(Long codeemp) {
        this.codeemp = codeemp;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public List<Affecter> getAffectations() {
        return affectations;
    }

    public void setAffectations(List<Affecter> affectations) {
        this.affectations = affectations;
    }

    @Override
    public String toString() {
        return "Employe{codeemp=" + codeemp + ", nom='" + nom + "', prenom='" + prenom + "', poste='" + poste + "'}";
    }
}
