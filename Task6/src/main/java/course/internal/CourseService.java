package course.internal;

import course.CourseApi;
import course.CourseInfo;
import course.CreateCourseInfo;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;
import course.internal.domain.Lesson;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService implements CourseApi {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseInfo> getCourses() {
        return courseRepository.findAll().stream()
                .map(this::toCourseInfo)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CourseInfo getCourse(Integer id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Курс с id " + id + " не найден"));
        return toCourseInfo(course);
    }

    @Override
    public void createCourse(CreateCourseInfo info) {
        Course course = new Course(info.getTitle(), info.getDescription());
        for (String title : info.getLessons()) {
            course.addLesson(title);
        }
        courseRepository.save(course);
    }

    private CourseInfo toCourseInfo(Course course) {
        List<String> lessons = course.getLessons().stream()
                .map(Lesson::getTitle)
                .toList();
        return new CourseInfo(course.getId(), course.getTitle(), course.getDescription(), lessons);
    }
}
