package course.internal.infrastructure.memory;

import course.internal.domain.Course;
import course.internal.domain.CourseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("courseRepositoryInMemory")
public class CourseRepositoryInMemoryImpl implements CourseRepository {
    private final List<Course> courses = List.of(
            new Course(4, "Spring", "Бины и аннотации Spring", "Сидиков"),
            new Course(5, "Алгебра", "Многочлены и уравнения", "Гарипов")
    );

    @Override
    public List<Course> findAll() {
        return courses;
    }

    @Override
    public Optional<Course> findById(Integer id) {
        return courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst();
    }
}
