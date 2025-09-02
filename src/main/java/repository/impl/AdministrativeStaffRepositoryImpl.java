package repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.AdministrativeStaff;
import repository.AdministrativeStaffRepository;
import util.EntityManagerProvider;

import java.util.List;

public class AdministrativeStaffRepositoryImpl extends BaseRepositoryImpl<Long, AdministrativeStaff> implements AdministrativeStaffRepository {

        @Override
        public Class<AdministrativeStaff> getEntityClass() {
            return AdministrativeStaff.class;
        }


        @Override
        public List<AdministrativeStaff> findByEmail(String email) {
            EntityManager entityManager = EntityManagerProvider.getEntityManager();
            return entityManager.createQuery(
                            "select a from AdministrativeStaff a where a.email = :email", AdministrativeStaff.class)
                    .setParameter("email", email)
                    .getResultList();
        }

        @Override
        public AdministrativeStaff updateNameAndEmail(Long id, String name, String email) {
            EntityManager em = EntityManagerProvider.getEntityManager();
            EntityTransaction transaction = em.getTransaction();
            try {
                transaction.begin();
                AdministrativeStaff administrativeStaff = em.find(AdministrativeStaff.class, id);

                if (administrativeStaff == null) {
                    return null;
                } else {
                    if (name != null) administrativeStaff.setName(name);
                    if (email != null) administrativeStaff.setEmail(email);
                }
                transaction.commit();
                return administrativeStaff;

            } catch (Exception e) {
                transaction.rollback();
                throw new PersistenceException("Update failed " + e.getMessage());

            } finally {
                em.close();
            }
        }

}







