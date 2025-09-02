package repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.Grade;
import repository.GradeRepository;
import util.EntityManagerProvider;

import java.util.List;

public class GradeRepositoryImpl extends BaseRepositoryImpl<Long, Grade> implements GradeRepository {
    @Override
    public Class<Grade> getEntityClass() {
        return Grade.class;
    }

    @Override
    public List<Grade> findBySemester(String semester) {
        EntityManager entityManager = EntityManagerProvider.getEntityManager();
        return entityManager.createQuery(
                        "select g from Grade g where g.semester = :semester", Grade.class)
                .setParameter("semester", semester)
                .getResultList();
    }

    @Override
    public Grade updateSemesterAndValue(Long id, String semester, Integer value) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Grade grade = em.find(Grade.class, id);

            if (grade == null) {
                return null;
            } else {
                if (semester != null) grade.setSemester(semester);
                if (value != null) grade.setValue(value);
            }
            transaction.commit();
            return grade;

        } catch (Exception e) {
            transaction.rollback();
            throw new PersistenceException("Update failed " + e.getMessage());

        } finally {
            em.close();
        }
    }
}
