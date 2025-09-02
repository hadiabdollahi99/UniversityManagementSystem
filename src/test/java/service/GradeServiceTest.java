package service;

import exception.DuplicateCourseNameException;
import model.Course;
import model.Grade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import repository.CourseRepository;
import repository.GradeRepository;
import repository.impl.CourseRepositoryImpl;
import repository.impl.GradeRepositoryImpl;
import service.impl.CourseServiceImpl;
import service.impl.GradeServiceImpl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GradeServiceTest {
    private GradeRepository gradeRepository;

    private GradeService gradeService;

    @BeforeEach
    void setup(){
        gradeRepository = new GradeRepositoryImpl();
        gradeService = new GradeServiceImpl(gradeRepository);
    }



    @Test
    @DisplayName("Check Passing grade")
    void CheckingTheGrade_isPassing_ShouldReturnTrue(){

        String semester = "Winter 2025";
        Integer gradeValue = 15;

        Grade grade = new Grade(semester, gradeValue);

        boolean result = grade.isPassing();

        assertTrue(result);


    }

    @Test
    @DisplayName("Check Failing grade")
    void CheckingTheGrade_IsFailing_ShouldReturnFalse(){

        String semester = "Winter 2025";
        Integer gradeValue = 8;

        Grade grade = new Grade(semester, gradeValue);

        boolean result = grade.isPassing();

        assertFalse(result);


    }



}
