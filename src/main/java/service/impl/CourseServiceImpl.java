package service.impl;

import exception.DuplicateCourseNameException;
import model.Course;
import repository.CourseRepository;
import service.CourseService;

import java.util.List;
import java.util.stream.Collectors;

public class CourseServiceImpl extends BaseServiceImpl<Long, Course, CourseRepository> implements CourseService {
    protected CourseRepository courseRepository;

    public CourseServiceImpl (CourseRepository courseRepository) {
        super(courseRepository);
        this.courseRepository = courseRepository;
    }

    @Override
    public Course saveOrUpdate(Course course) {
        List<Course> foundedCourse = courseRepository.findByCourseName(course.getName());
        if (!foundedCourse.isEmpty()) {
            throw new DuplicateCourseNameException("This course name already exists");
        }
        return courseRepository.saveOrUpdate(course);
    }


    @Override
    public List<Course> findByCourseName(String courseName) {
        return courseRepository.findByCourseName(courseName);
    }

    @Override
    public Course updateCourseNameAndCredits(Long id, String courseName, Double credits) {
        if (id != null){
            return courseRepository.updateCourseNameAndCredits(id, courseName, credits);
        }
        return null;
    }

    @Override
    public List<Course> findCourseCreditsGreaterThan(Double credit) {
        return courseRepository.findAll().stream()
                .filter(course -> course.getCredits() > credit)
                .collect(Collectors.toList());
    }

    @Override
    public Double calculateAverageCredit() {
        return courseRepository.findAll().stream()
                .mapToDouble(Course::getCredits)
                .average()
                .orElse(0.0);
    }
}

