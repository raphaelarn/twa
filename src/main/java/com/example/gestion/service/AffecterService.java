package com.example.gestion.service;

import com.example.gestion.dao.AffecterDAO;
import com.example.gestion.dao.EmployeDAO;
import com.example.gestion.dao.LieuDAO;
import com.example.gestion.model.Affecter;
import com.example.gestion.model.AffecterId;
import com.example.gestion.model.Employe;
import com.example.gestion.model.Lieu;

import java.time.LocalDate;
import java.util.List;

public class AffecterService {

    private final AffecterDAO affecterDAO = new AffecterDAO();
    private final EmployeDAO employeDAO = new EmployeDAO();
    private final LieuDAO lieuDAO = new LieuDAO();

    public void createAffectation(Long codeemp, Long codelieu, LocalDate date) {
        if (codeemp == null) throw new IllegalArgumentException("L'employé est obligatoire");
        if (codelieu == null) throw new IllegalArgumentException("Le lieu est obligatoire");
        if (date == null) throw new IllegalArgumentException("La date est obligatoire");

        Employe employe = employeDAO.findById(codeemp);
        if (employe == null) throw new IllegalArgumentException("Employé introuvable");

        Lieu lieu = lieuDAO.findById(codelieu);
        if (lieu == null) throw new IllegalArgumentException("Lieu introuvable");

        Affecter affecter = new Affecter(employe, lieu, date);
        affecterDAO.save(affecter);
    }

    public List<Affecter> getAllAffectations() {
        return affecterDAO.findAll();
    }

    public List<Affecter> getAffectationsByEmploye(Long codeemp) {
        return affecterDAO.findByEmploye(codeemp);
    }

    public List<Affecter> getAffectationsByLieu(Long codelieu) {
        return affecterDAO.findByLieu(codelieu);
    }

    public void deleteAffectation(Long codeemp, Long codelieu, LocalDate date) {
        affecterDAO.delete(new AffecterId(codeemp, codelieu, date));
    }
}
