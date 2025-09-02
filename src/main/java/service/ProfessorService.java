package service;

import model.Professor;

import java.util.List;

public interface ProfessorService extends BaseService<Long, Professor> {
    List<Professor> findByEmail(String email);

    Professor updateNameAndEmail(Long id, String name, String email);
}
