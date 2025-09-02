package service.impl;

import exception.DuplicateEmailException;
import model.Professor;
import repository.ProfessorRepository;
import service.ProfessorService;

import java.util.List;

public class ProfessorServiceImpl extends BaseServiceImpl<Long, Professor, ProfessorRepository> implements ProfessorService {
    protected ProfessorRepository professorRepository;

    public ProfessorServiceImpl(ProfessorRepository professorRepository) {
        super(professorRepository);
        this.professorRepository = professorRepository;
    }

    @Override
    public Professor saveOrUpdate(Professor professor) {
        List<Professor> foundedProfessor = professorRepository.findByEmail(professor.getEmail());
        if (!foundedProfessor.isEmpty()) {
            throw new DuplicateEmailException("This email address already exists");
        }
        return professorRepository.saveOrUpdate(professor);
    }



    @Override
    public List<Professor> findByEmail(String email) {
        return professorRepository.findByEmail(email);
    }

    @Override
    public Professor updateNameAndEmail(Long id, String name, String email) {
        if (id != null) {
            return professorRepository.updateNameAndEmail(id, name, email);
        }
        return null;
    }
}
