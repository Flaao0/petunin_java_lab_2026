package course.internal;

import course.CourseApi;
import course.CourseInfo;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;
import course.internal.notifiers.CourseNotifier;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService implements CourseApi {
    private final CourseRepository courseRepository;
    private final CourseRepository courseRepositoryInMemory;
    private final Optional<CourseNotifier> courseNotifier;

    public CourseService(CourseRepository courseRepository,
                         @Qualifier("courseRepositoryInMemory") CourseRepository courseRepositoryInMemory,
                         Optional<CourseNotifier> courseNotifier) {
        this.courseRepository = courseRepository;
        this.courseRepositoryInMemory = courseRepositoryInMemory;
        this.courseNotifier = courseNotifier;
    }

    @Override
    public List<CourseInfo> getCourses() {
        return courseRepository.findAll().stream()
                .map(this::toCourseInfo)
                .toList();
    }

    @Override
    public CourseInfo getCourse(Integer id) {
        Course course = courseRepository.findById(id)
                .or(() -> courseRepositoryInMemory.findById(id))
                .orElseThrow(() -> new IllegalArgumentException("Курс с id " + id + " не найден"));
        courseNotifier.ifPresent(notifier -> notifier.sendNotification(course));
        return toCourseInfo(course);
    }

    private CourseInfo toCourseInfo(Course course) {
        return new CourseInfo(course.getId(), course.getTitle(), course.getDescription(), course.getTeacher());
    }
}
