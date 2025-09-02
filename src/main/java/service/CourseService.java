package service;

import model.Course;

import java.util.List;

public interface CourseService extends BaseService<Long, Course> {
    List<Course> findByCourseName(String courseName);

    Course updateCourseNameAndCredits (Long id, String courseName, Double credits);

    List<Course> findCourseCreditsGreaterThan(Double credit);

    Double calculateAverageCredit();
}
