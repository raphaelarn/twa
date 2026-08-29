package com.example.gestion.dao;

import com.example.gestion.config.HibernateUtil;
import com.example.gestion.model.Lieu;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class LieuDAO {

    public Long save(Lieu lieu) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(lieu);
            tx.commit();
            return lieu.getCodelieu();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Erreur lors de l'enregistrement du lieu", e);
        }
    }

    public Lieu findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Lieu.class, id);
        }
    }

    public List<Lieu> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Lieu order by codelieu", Lieu.class).list();
        }
    }

    public void update(Lieu lieu) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(lieu);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Erreur lors de la modification du lieu", e);
        }
    }

    public void delete(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Lieu lieu = session.get(Lieu.class, id);
            if (lieu == null) {
                throw new IllegalArgumentException("Lieu introuvable (code " + id + ")");
            }
            if (!lieu.getAffectations().isEmpty()) {
                throw new IllegalStateException("Impossible de supprimer : ce lieu possède des affectations");
            }
            session.remove(lieu);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
