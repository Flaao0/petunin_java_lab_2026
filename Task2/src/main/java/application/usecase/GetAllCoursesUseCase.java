package application.usecase;

import domain.model.Course;
import domain.repository.CourseRepository;
import java.util.List;

public class GetAllCoursesUseCase {
    private final CourseRepository courseRepository;

    public GetAllCoursesUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> execute() {
        return courseRepository.findAll();
    }
}
