package com.example.gestion.service;

import com.example.gestion.dao.EmployeDAO;
import com.example.gestion.model.Employe;

import java.util.List;

public class EmployeService {

    private final EmployeDAO employeDAO = new EmployeDAO();

    public Long createEmploye(Employe employe) {
        validate(employe);
        return employeDAO.save(employe);
    }

    public Employe getEmploye(Long id) {
        Employe employe = employeDAO.findById(id);
        if (employe == null) {
            throw new IllegalArgumentException("Employé introuvable (code " + id + ")");
        }
        return employe;
    }

    public List<Employe> getAllEmployes() {
        return employeDAO.findAll();
    }

    public void updateEmploye(Employe employe) {
        validate(employe);
        employeDAO.update(employe);
    }

    public void deleteEmploye(Long id) {
        employeDAO.delete(id);
    }

    public List<Employe> searchEmployes(String search) {
        if (search == null || search.trim().isEmpty()) {
            return getAllEmployes();
        }
        return employeDAO.searchByCodeOrName(search.trim());
    }

    private void validate(Employe employe) {
        if (employe.getNom() == null || employe.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }
        if (employe.getPrenom() == null || employe.getPrenom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le prénom est obligatoire");
        }
        if (employe.getPoste() == null || employe.getPoste().trim().isEmpty()) {
            throw new IllegalArgumentException("Le poste est obligatoire");
        }
    }
}
