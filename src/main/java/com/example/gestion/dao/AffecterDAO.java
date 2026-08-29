package com.example.gestion.dao;

import com.example.gestion.config.HibernateUtil;
import com.example.gestion.model.Affecter;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class AffecterDAO {

    public void save(Affecter affecter) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Affecter existing = session.get(Affecter.class, affecter.getId());
            if (existing != null) {
                throw new IllegalStateException("Cette affectation existe déjà pour cet employé, ce lieu et cette date");
            }

            session.persist(affecter);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public Affecter findById(com.example.gestion.model.AffecterId id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Affecter.class, id);
        }
    }

    public List<Affecter> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "select a from Affecter a join fetch a.employe join fetch a.lieu order by a.id.date desc",
                    Affecter.class).list();
        }
    }

    public List<Affecter> findByEmploye(Long codeemp) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Affecter> query = session.createQuery(
                    "select a from Affecter a join fetch a.lieu where a.employe.codeemp = :codeemp",
                    Affecter.class);
            query.setParameter("codeemp", codeemp);
            return query.list();
        }
    }

    public List<Affecter> findByLieu(Long codelieu) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Affecter> query = session.createQuery(
                    "select a from Affecter a join fetch a.employe where a.lieu.codelieu = :codelieu",
                    Affecter.class);
            query.setParameter("codelieu", codelieu);
            return query.list();
        }
    }

    public void delete(com.example.gestion.model.AffecterId id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Affecter affecter = session.get(Affecter.class, id);
            if (affecter == null) {
                throw new IllegalArgumentException("Affectation introuvable");
            }
            session.remove(affecter);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Erreur lors de la suppression de l'affectation", e);
        }
    }
}
