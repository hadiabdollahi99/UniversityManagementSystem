package service;


import exception.DuplicateEmailException;
import model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import repository.StudentRepository;
import repository.impl.StudentRepositoryImpl;
import service.impl.StudentServiceImpl;

import static org.junit.jupiter.api.Assertions.*;

public class StudentServiceTest {

    private StudentRepository studentRepository;

    private StudentService studentService;

    @BeforeEach
    void setup(){
        studentRepository = new StudentRepositoryImpl();
        studentService = new StudentServiceImpl(studentRepository);
    }



    @Test
    @DisplayName("My Database Add Student test")
    void addNewStudent_WithValidData_ShouldSaveStudent(){

        String name = "John Doe";
        String email = "john.doe@university.edu";
        String major = "Computer Science";

        Student expectedStudent = new Student(name, email, major);

        Student result = studentService.saveOrUpdate(new Student(name, email, major));


        assertEquals(expectedStudent.getName(), result.getName());
        assertEquals(expectedStudent.getEmail(), result.getEmail());
        assertEquals(expectedStudent.getMajor(), result.getMajor());
//        assertEquals(expectedStudent.getId(), result.getId());
        assertNotEquals(expectedStudent.getId(), result.getId());

    }

    @Test
    @DisplayName("Check Duplicated student email test")
    void addNewStudent_WithDuplicatedEmail_ShouldThrowDuplicateEmailException(){
        String name = "John Doe";
        String email = "john.doe@university.edu";
        String major = "Computer Science";

        Student student1 = new Student(name, email, major);
        studentService.saveOrUpdate(student1);

        String name2 = "Anna Jou";
//        String email2 = "anna.jou@university.edu";
        String major2 = "Designer";

        Student student2 = new Student(name2, email, major2);
        assertThrows(DuplicateEmailException.class, () -> studentService.saveOrUpdate(student2));

    }



}
