package service;

import model.People;
import model.Professor;

import java.util.List;

public interface PeopleService extends BaseService<Long, People> {
    List<People> findByEmail(String email);

    People updateNameAndEmail(Long id, String name, String email);

    List<Professor> findProfessorSalaryGreaterThan (Double salary);
}


