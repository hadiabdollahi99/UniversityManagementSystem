package service;

import exception.DuplicateCourseNameException;
import model.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import repository.CourseRepository;
import repository.impl.CourseRepositoryImpl;

import service.impl.CourseServiceImpl;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class CourseServiceTest {

    private CourseRepository courseRepository;

    private CourseService courseService;

    @BeforeEach
    void setup(){
        courseRepository = new CourseRepositoryImpl();
        courseService = new CourseServiceImpl(courseRepository);
    }



    @Test
    @DisplayName("Check Duplicated course name test")
    void validateCourseName_WithDuplicatedName_ShouldThrowDuplicateCourseNameException(){

        String courseName = "Introduction to Programming";
        Double credit = 3.0;


        Course course1 = new Course(courseName,credit);
        courseService.saveOrUpdate(course1);

//        String courseName2 = "Design";
        Double credit2 = 4.0;
        Course course2 = new Course(courseName,credit2);


        assertThrows(DuplicateCourseNameException.class, () -> courseService.saveOrUpdate(course2));
    }

}
