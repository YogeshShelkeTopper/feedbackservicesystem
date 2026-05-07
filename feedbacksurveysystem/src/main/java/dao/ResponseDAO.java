package dao;

import entity.Response;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class ResponseDAO {

    public void saveResponse(Response response) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(response);
            tx.commit();
        }
    }

    public Response getResponseById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Response.class, id);
        }
    }

    public List<Response> getAllResponses() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Response", Response.class).list();
        }
    }

    public void updateResponse(Response response) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.update(response);
            tx.commit();
        }
    }

    public void deleteResponse(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Response response = session.get(Response.class, id);
            if (response != null) {
                session.delete(response);
            }
            tx.commit();
        }
    }
}
