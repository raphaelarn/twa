package com.example.gestion.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lieu")
public class Lieu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codelieu")
    private Long codelieu;

    @Column(name = "designation", nullable = false, length = 150)
    private String designation;

    @Column(name = "province", nullable = false, length = 100)
    private String province;

    @OneToMany(mappedBy = "lieu", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Affecter> affectations = new ArrayList<>();

    public Lieu() {
    }

    public Lieu(String designation, String province) {
        this.designation = designation;
        this.province = province;
    }

    public Long getCodelieu() {
        return codelieu;
    }

    public void setCodelieu(Long codelieu) {
        this.codelieu = codelieu;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public List<Affecter> getAffectations() {
        return affectations;
    }

    public void setAffectations(List<Affecter> affectations) {
        this.affectations = affectations;
    }

    @Override
    public String toString() {
        return "Lieu{codelieu=" + codelieu + ", designation='" + designation + "', province='" + province + "'}";
    }
}
