package service;

import model.AdministrativeStaff;

import java.util.List;

public interface AdministrativeStaffService extends BaseService<Long, AdministrativeStaff> {
    List<AdministrativeStaff> findByEmail(String email);

    AdministrativeStaff updateNameAndEmail(Long id, String name, String email);
}
