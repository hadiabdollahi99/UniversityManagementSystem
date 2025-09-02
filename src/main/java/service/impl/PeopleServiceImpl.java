package service.impl;

import model.People;
import model.Professor;
import repository.PeopleRepository;
import service.PeopleService;

import java.util.List;
import java.util.stream.Collectors;

public class PeopleServiceImpl extends BaseServiceImpl<Long, People, PeopleRepository> implements PeopleService {
    protected PeopleRepository peopleRepository;

    public PeopleServiceImpl (PeopleRepository peopleRepository) {
        super(peopleRepository);
        this.peopleRepository = peopleRepository;
    }


    @Override
    public List<People> findByEmail(String email) {
        return peopleRepository.findByEmail(email);
    }

    @Override
    public People updateNameAndEmail(Long id, String name, String email) {
        if (id != null){
            return peopleRepository.updateNameAndEmail(id, name, email);
        }
        return null;
    }

    @Override
    public List<Professor> findProfessorSalaryGreaterThan(Double salary) {
        return peopleRepository.findAll().stream()
                .filter(people -> people instanceof Professor)
                .map(people -> (Professor) people)
                .filter(professor -> professor.getSalary() > salary)
                .collect(Collectors.toList());
    }
}