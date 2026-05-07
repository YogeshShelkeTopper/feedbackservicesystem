package dao;

import entity.Survey;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class SurveyDAO {

    public void saveSurvey(Survey survey) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(survey);
            tx.commit();
        }
    }

    public Survey getSurveyById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Survey.class, id);
        }
    }

    public List<Survey> getAllSurveys() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Survey", Survey.class).list();
        }
    }

    public void updateSurvey(Survey survey) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.update(survey);
            tx.commit();
        }
    }

    public void deleteSurvey(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Survey survey = session.get(Survey.class, id);
            if (survey != null) session.delete(survey);
            tx.commit();
        }
    }
}
