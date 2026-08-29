package com.example.gestion.dao;

import com.example.gestion.config.HibernateUtil;
import com.example.gestion.model.Employe;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EmployeDAO {

    public Long save(Employe employe) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(employe);
            tx.commit();
            return employe.getCodeemp();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Erreur lors de l'enregistrement de l'employé", e);
        }
    }

    public Employe findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Employe.class, id);
        }
    }

    public List<Employe> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Employe order by codeemp", Employe.class).list();
        }
    }

    public void update(Employe employe) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(employe);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Erreur lors de la modification de l'employé", e);
        }
    }

    public void delete(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Employe employe = session.get(Employe.class, id);
            if (employe == null) {
                throw new IllegalArgumentException("Employé introuvable (code " + id + ")");
            }
            session.remove(employe);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Erreur lors de la suppression de l'employé (vérifier ses affectations)", e);
        }
    }

    // Recherche par code (si le terme est numérique) ou par nom (LIKE, insensible à la casse)
    public List<Employe> searchByCodeOrName(String search) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "from Employe e where lower(e.nom) like :term "
                    + "or lower(e.prenom) like :term "
                    + "or str(e.codeemp) like :termExact";
            Query<Employe> query = session.createQuery(hql, Employe.class);
            query.setParameter("term", "%" + search.toLowerCase() + "%");
            query.setParameter("termExact", "%" + search + "%");
            return query.list();
        }
    }
}
