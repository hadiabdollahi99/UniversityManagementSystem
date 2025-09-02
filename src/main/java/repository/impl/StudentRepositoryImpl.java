package repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.Student;
import repository.StudentRepository;
import util.EntityManagerProvider;

import java.util.List;

public class StudentRepositoryImpl extends BaseRepositoryImpl<Long, Student> implements StudentRepository {

    @Override
    public Class<Student> getEntityClass() {
        return Student.class;
    }


    @Override
    public List<Student> findByEmail(String email) {
        EntityManager entityManager = EntityManagerProvider.getEntityManager();
        return entityManager.createQuery(
                        "select s from Student s where s.email = :email", Student.class)
                .setParameter("email", email)
                .getResultList();
    }

    @Override
    public Student updateNameAndEmail(Long id, String name, String email) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Student student = em.find(Student.class, id);

            if (student == null) {
                return null;
            } else {
                if (name != null) student.setName(name);
                if (email != null) student.setEmail(email);
            }
            transaction.commit();
            return student;

        } catch (Exception e) {
            transaction.rollback();
            throw new PersistenceException("Update failed " + e.getMessage());

        } finally {
            em.close();
        }
    }
}
