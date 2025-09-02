package repository;

import model.AdministrativeStaff;

import java.util.List;

public interface AdministrativeStaffRepository extends BaseRepository<Long, AdministrativeStaff> {
    List<AdministrativeStaff> findByEmail(String email);

    AdministrativeStaff updateNameAndEmail(Long id, String name, String email);
}
