package course.internal;

import course.CourseApi;
import course.CourseInfo;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CourseService implements CourseApi {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<CourseInfo> getCourses() {
        return courseRepository.findAll().stream()
                .map(this::toCourseInfo)
                .toList();
    }

    @Override
    public CourseInfo getCourse(Integer id) {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new IllegalArgumentException("Курс с id " + id + " не найден");
        }
        return toCourseInfo(course);
    }

    private CourseInfo toCourseInfo(Course course) {
        return new CourseInfo(course.getId(), course.getTitle(), course.getDescription(), course.getTeacher());
    }
}
