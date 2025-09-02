package repository;

import model.Course;

import java.util.List;

public interface CourseRepository extends BaseRepository<Long, Course> {
    List<Course> findByCourseName(String courseName);

    Course updateCourseNameAndCredits (Long id, String courseName, Double credits);
}
