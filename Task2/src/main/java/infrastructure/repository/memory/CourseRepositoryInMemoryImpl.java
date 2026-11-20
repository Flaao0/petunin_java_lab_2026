package infrastructure.repository.memory;

import domain.model.Course;
import domain.repository.CourseRepository;

import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryInMemoryImpl implements CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepositoryInMemoryImpl() {
        courses.add(new Course("Математика", "Гарипов"));
        courses.add(new Course("Java", "Сидиков"));
        courses.add(new Course("Питон", "Леухин"));
    }

    @Override
    public List<Course> findAll() {
        return courses;
    }
}
