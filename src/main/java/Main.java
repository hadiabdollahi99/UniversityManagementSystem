import model.*;
import repository.*;
import repository.impl.*;
import service.*;
import service.impl.*;


import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PeopleRepository peopleRepository = new PeopleRepositoryImpl();
        StudentRepository studentRepository = new StudentRepositoryImpl();
        CourseRepository courseRepository = new CourseRepositoryImpl();
        GradeRepository gradeRepository = new GradeRepositoryImpl();
        ProfessorRepository professorRepository = new ProfessorRepositoryImpl();
        AdministrativeStaffRepository administrativeStaffRepository = new AdministrativeStaffRepositoryImpl();
        PeopleService peopleService = new PeopleServiceImpl(peopleRepository);
        StudentService studentService = new StudentServiceImpl(studentRepository);
        CourseService courseService = new CourseServiceImpl(courseRepository);
        GradeService gradeService = new GradeServiceImpl(gradeRepository);
        ProfessorService professorService = new ProfessorServiceImpl(professorRepository);
        AdministrativeStaffService administrativeStaffService = new AdministrativeServiceImpl(administrativeStaffRepository);


        Professor prof1 = new Professor("Dr. Emily Chen", "e.chen@university.edu", 85000.0);
        Professor prof2 = new Professor("Dr. Marcus Johnson", "m.johnson@university.edu", 92000.0);
        Professor prof3 = new Professor("Dr. Sofia Rodriguez", "s.rodriguez@university.edu", 78000.0);
        Professor prof4 = new Professor("Dr. Kenji Tanaka", "k.tanaka@university.edu", 88000.0);
        Professor prof5 = new Professor("Dr. Amina Bello", "a.bello@university.edu", 95000.0);

        AdministrativeStaff staff1 = new AdministrativeStaff("Robert Smith", "r.smith@university.edu", PositionStatus.REGISTRAR);
        AdministrativeStaff staff2 = new AdministrativeStaff("Lisa Brown", "l.brown@university.edu", PositionStatus.SECRETARY);
        AdministrativeStaff staff3 = new AdministrativeStaff("David Wilson", "d.wilson@university.edu", PositionStatus.PROGRAM_COORDINATOR);
        AdministrativeStaff staff4 = new AdministrativeStaff("Maria Garcia", "m.garcia@university.edu", PositionStatus.PROGRAM_COORDINATOR);
        AdministrativeStaff staff5 = new AdministrativeStaff("James Brown", "j.brown@university.edu", PositionStatus.ADMISSIONS_OFFICER);

        Student student1 = new Student("Alice Thompson", "a.thompson@university.edu", "Computer Science");
        Student student2 = new Student("Bob Miller", "b.miller@university.edu", "Mathematics");
        Student student3 = new Student("Charlie Davis", "c.davis@university.edu", "Physics");
        Student student4 = new Student("Diana Lopez", "d.lopez@university.edu", "English Literature");
        Student student5 = new Student("Ethan Clark", "e.clark@university.edu", "Data Science");

        Grade grade1 = new Grade("Fall 2024", 15);
        Grade grade2 = new Grade("Fall 2024", 9);
        Grade grade3 = new Grade("Fall 2024", 19);
        Grade grade4 = new Grade("Spring 2024", 5);
        Grade grade5 = new Grade("Spring 2024", 17);

        Course course1 = new Course("Introduction to Programming", 4.0);
        Course course2 = new Course("Calculus II", 3.0);
        Course course3 = new Course("General Physics I", 4.0);
        Course course4 = new Course("Advanced Composition", 3.0);
        Course course5 = new Course("Data Structures and Algorithms", 4.0);
        try {
            studentService.saveOrUpdate(student1);
            studentService.saveOrUpdate(student2);
            studentService.saveOrUpdate(student3);
            studentService.saveOrUpdate(student4);
            studentService.saveOrUpdate(student5);
            professorService.saveOrUpdate(prof1);
            professorService.saveOrUpdate(prof2);
            professorService.saveOrUpdate(prof3);
            professorService.saveOrUpdate(prof4);
            professorService.saveOrUpdate(prof5);
            administrativeStaffService.saveOrUpdate(staff1);
            administrativeStaffService.saveOrUpdate(staff2);
            administrativeStaffService.saveOrUpdate(staff3);
            administrativeStaffService.saveOrUpdate(staff4);
            administrativeStaffService.saveOrUpdate(staff5);
            gradeService.saveOrUpdate(grade1);
            gradeService.saveOrUpdate(grade2);
            gradeService.saveOrUpdate(grade3);
            gradeService.saveOrUpdate(grade4);
            gradeService.saveOrUpdate(grade5);
            courseService.saveOrUpdate(course1);
            courseService.saveOrUpdate(course2);
            courseService.saveOrUpdate(course3);
            courseService.saveOrUpdate(course4);
            courseService.saveOrUpdate(course5);

            peopleService.findProfessorSalaryGreaterThan(90000.0).forEach(System.out::println);
            System.out.println("--------------------------------------------------");
            gradeService.findBySemester("Fall 2024").forEach(System.out::println);
            System.out.println("--------------------------------------------------");
            courseService.findCourseCreditsGreaterThan(3.0);
            System.out.println("--------------------------------------------------");
            System.out.println(courseService.calculateAverageCredit());

        } catch (RuntimeException exception) {
        System.out.println(exception.getMessage());
        }




    }
}
