package service;

import entities.Course;
import repository.CourseRepositoryInMemoryImpl;

import java.util.List;

public class CourseService {

    private final CourseRepositoryInMemoryImpl courseRepository;

    public CourseService() {
        this.courseRepository = new CourseRepositoryInMemoryImpl();
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAdd();
    }
}
