package repository;

import model.Professor;

import java.util.List;

public interface ProfessorRepository extends BaseRepository<Long, Professor> {
    List<Professor> findByEmail(String email);

    Professor updateNameAndEmail(Long id, String name, String email);
}
