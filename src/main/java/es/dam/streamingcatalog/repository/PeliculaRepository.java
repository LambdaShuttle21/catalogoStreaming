package es.dam.streamingcatalog.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import es.dam.streamingcatalog.HibernateUtil;
import es.dam.streamingcatalog.model.Pelicula;

public class PeliculaRepository {

    public void save(Pelicula pelicula) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(pelicula);
            tx.commit();
        }
    }

    public Pelicula findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Pelicula.class, id);
        }
    }

    public List<Pelicula> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Pelicula> query = session.createQuery("FROM Pelicula", Pelicula.class);
            return query.list();
        }
    }

    public List<Pelicula> findByAnioMayorQue(int anio) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Pelicula> query = session.createQuery(
                "FROM Pelicula p WHERE p.anioLanzamiento > :anio", Pelicula.class);
            query.setParameter("anio", anio);
            return query.list();
        }
    }

    public void update(Object pelicula) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(pelicula);
            tx.commit();
        }
    }

    public void delete(Pelicula pelicula) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.remove(pelicula);
            tx.commit();
        }
    }
}

