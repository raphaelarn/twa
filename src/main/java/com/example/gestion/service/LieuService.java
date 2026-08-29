package com.example.gestion.service;

import com.example.gestion.dao.LieuDAO;
import com.example.gestion.model.Lieu;

import java.util.List;

public class LieuService {

    private final LieuDAO lieuDAO = new LieuDAO();

    public Long createLieu(Lieu lieu) {
        validate(lieu);
        return lieuDAO.save(lieu);
    }

    public Lieu getLieu(Long id) {
        Lieu lieu = lieuDAO.findById(id);
        if (lieu == null) {
            throw new IllegalArgumentException("Lieu introuvable (code " + id + ")");
        }
        return lieu;
    }

    public List<Lieu> getAllLieux() {
        return lieuDAO.findAll();
    }

    public void updateLieu(Lieu lieu) {
        validate(lieu);
        lieuDAO.update(lieu);
    }

    public void deleteLieu(Long id) {
        lieuDAO.delete(id);
    }

    private void validate(Lieu lieu) {
        if (lieu.getDesignation() == null || lieu.getDesignation().trim().isEmpty()) {
            throw new IllegalArgumentException("La désignation est obligatoire");
        }
        if (lieu.getProvince() == null || lieu.getProvince().trim().isEmpty()) {
            throw new IllegalArgumentException("La province est obligatoire");
        }
    }
}
