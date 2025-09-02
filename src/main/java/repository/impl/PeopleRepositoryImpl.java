package repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.People;
import repository.PeopleRepository;
import util.EntityManagerProvider;

import java.util.List;

public class PeopleRepositoryImpl extends BaseRepositoryImpl<Long, People> implements PeopleRepository {

    @Override
    public Class<People> getEntityClass() {
        return People.class;
    }


    @Override
    public List<People> findByEmail(String email) {
        EntityManager entityManager = EntityManagerProvider.getEntityManager();
        return entityManager.createQuery(
                        "select p from People p where p.email = :email", People.class)
                .setParameter("email", email)
                .getResultList();
    }

    @Override
    public People updateNameAndEmail(Long id, String name, String email) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            People people = em.find(People.class, id);

            if (people == null) {
                return null;
            } else {
                if (name != null) people.setName(name);
                if (email != null) people.setEmail(email);
            }
            transaction.commit();
            return people;

        } catch (Exception e) {
            transaction.rollback();
            throw new PersistenceException("Update failed " + e.getMessage());

        } finally {
            em.close();
        }
    }
}


