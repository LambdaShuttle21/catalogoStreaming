package es.dam.streamingcatalog.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import es.dam.streamingcatalog.HibernateUtil;
import es.dam.streamingcatalog.model.Estudio;

public class EstudioRepository {

    public void save(Estudio estudio) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(estudio);
            tx.commit();
        }
    }

    public Estudio findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Estudio.class, id);
        }
    }

    public List<Estudio> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Estudio> query = session.createQuery("FROM Estudio", Estudio.class);
            return query.list();
        }
    }

    public void update(Estudio estudio) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(estudio);
            tx.commit();
        }
    }

    public void delete(Estudio estudio) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.remove(estudio);
            tx.commit();
        }
    }
}
