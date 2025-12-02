package es.dam.streamingcatalog.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import es.dam.streamingcatalog.HibernateUtil;
import es.dam.streamingcatalog.model.Critica;

public class CriticaRepository {

    public void save(Critica critica) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(critica);
            tx.commit();
        }
    }

    public Critica findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Critica.class, id);
        }
    }

    public List<Critica> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Critica> query = session.createQuery("FROM Critica", Critica.class);
            return query.list();
        }
    }

    public void update(Critica critica) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(critica);
            tx.commit();
        }
    }

    public void delete(Critica critica) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.remove(critica);
            tx.commit();
        }
    }
}

