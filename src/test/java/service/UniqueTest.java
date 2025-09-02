package service;

import exception.DuplicateEmailException;
import model.Professor;
import model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import repository.ProfessorRepository;
import repository.StudentRepository;
import repository.impl.ProfessorRepositoryImpl;
import repository.impl.StudentRepositoryImpl;
import service.impl.ProfessorServiceImpl;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class UniqueTest {

    private ProfessorRepository professorRepository;

    private ProfessorService professorService;

    @BeforeEach
    void setup(){
        professorRepository = new ProfessorRepositoryImpl();
        professorService = new ProfessorServiceImpl(professorRepository);
    }


    @Test
    @DisplayName("Check Duplicated professor email test")
    void addNewProfessor_WithDuplicatedEmail_ShouldThrowDuplicateEmailException(){
        String name = "John Doe";
        String email = "john.doe@university.edu";
        Double Salary = 1000.0;

        Professor professor1 = new Professor(name, email, Salary);;
        professorService.saveOrUpdate(professor1);

        String name2 = "Anna Jou";
//        String email2 = "anna.joe@university.edu";
        Double Salary2 = 2000.0;

        Professor professor2 = new Professor(name2, email, Salary2);
        assertThrows(DuplicateEmailException.class, () -> professorService.saveOrUpdate(professor2));

    }
}
