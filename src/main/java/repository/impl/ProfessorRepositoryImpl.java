package repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.Professor;
import repository.ProfessorRepository;
import util.EntityManagerProvider;

import java.util.List;

public class ProfessorRepositoryImpl extends BaseRepositoryImpl<Long, Professor> implements ProfessorRepository {
    @Override
    public Class<Professor> getEntityClass() {
        return Professor.class;
    }


    @Override
    public List<Professor> findByEmail(String email) {
        EntityManager entityManager = EntityManagerProvider.getEntityManager();
        return entityManager.createQuery(
                        "select p from Professor p where p.email = :email", Professor.class)
                .setParameter("email", email)
                .getResultList();
    }

    @Override
    public Professor updateNameAndEmail(Long id, String name, String email) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Professor professor = em.find(Professor.class, id);

            if (professor == null) {
                return null;
            } else {
                if (name != null) professor.setName(name);
                if (email != null) professor.setEmail(email);
            }
            transaction.commit();
            return professor;

        } catch (Exception e) {
            transaction.rollback();
            throw new PersistenceException("Update failed " + e.getMessage());

        } finally {
            em.close();
        }
    }
}




