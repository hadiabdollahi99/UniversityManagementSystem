package service.impl;

import model.AdministrativeStaff;
import repository.AdministrativeStaffRepository;
import service.AdministrativeStaffService;

import java.util.List;

public class AdministrativeServiceImpl extends BaseServiceImpl<Long, AdministrativeStaff, AdministrativeStaffRepository> implements AdministrativeStaffService {
    protected AdministrativeStaffRepository administrativeStaffRepository;

    public AdministrativeServiceImpl(AdministrativeStaffRepository administrativeStaffRepository) {
        super(administrativeStaffRepository);
        this.administrativeStaffRepository = administrativeStaffRepository;
    }


    @Override
    public List<AdministrativeStaff> findByEmail(String email) {
        return administrativeStaffRepository.findByEmail(email);
    }

    @Override
    public AdministrativeStaff updateNameAndEmail(Long id, String name, String email) {
        if (id != null) {
            return administrativeStaffRepository.updateNameAndEmail(id, name, email);
        }
        return null;
    }
}
