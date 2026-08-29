package com.example.gestion.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "affecter")
public class Affecter {

    // Clé composite : codeemp + codelieu + date, portée par AffecterId
    @EmbeddedId
    private AffecterId id = new AffecterId();

    // MapsId relie chaque champ de l'id à la relation ManyToOne correspondante
    // sans dupliquer les colonnes en base
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codeemp")
    @JoinColumn(name = "codeemp")
    private Employe employe;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codelieu")
    @JoinColumn(name = "codelieu")
    private Lieu lieu;

    public Affecter() {
    }

    public Affecter(Employe employe, Lieu lieu, LocalDate date) {
        this.employe = employe;
        this.lieu = lieu;
        this.id = new AffecterId(employe.getCodeemp(), lieu.getCodelieu(), date);
    }

    public AffecterId getId() {
        return id;
    }

    public void setId(AffecterId id) {
        this.id = id;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public Lieu getLieu() {
        return lieu;
    }

    public void setLieu(Lieu lieu) {
        this.lieu = lieu;
    }

    public LocalDate getDate() {
        return id.getDate();
    }

    public void setDate(LocalDate date) {
        this.id.setDate(date);
    }

    @Override
    public String toString() {
        return "Affecter{codeemp=" + id.getCodeemp() + ", codelieu=" + id.getCodelieu()
                + ", date=" + id.getDate() + "}";
    }
}
