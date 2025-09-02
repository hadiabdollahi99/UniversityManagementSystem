package repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.Course;
import repository.CourseRepository;
import util.EntityManagerProvider;

import java.util.List;

public class CourseRepositoryImpl extends BaseRepositoryImpl<Long, Course> implements CourseRepository {

    @Override
    public Class<Course> getEntityClass() {
        return Course.class;
    }

    @Override
    public List<Course> findByCourseName(String courseName) {
        EntityManager entityManager = EntityManagerProvider.getEntityManager();
        return entityManager.createQuery(
                        "select c from Course c where c.name = :name", Course.class)
                .setParameter("name", courseName)
                .getResultList();
    }

    @Override
    public Course updateCourseNameAndCredits(Long id, String courseName, Double credits) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Course course = em.find(Course.class, id);

            if (course == null) {
                return null;
            } else {
                if (courseName != null) course.setName(courseName);
                if (credits != null) course.setCredits(credits);
            }
            transaction.commit();
            return course;

        } catch (Exception e) {
            transaction.rollback();
            throw new PersistenceException("Update failed " + e.getMessage());

        } finally {
            em.close();
        }
    }
}