package repository;

import entities.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryInMemoryImpl {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepositoryInMemoryImpl() {
        courses.add(new Course("Математика", "Гарипов"));
        courses.add(new Course("Java", "Сидиков"));
        courses.add(new Course("Питон", "Леухин"));
    }

    public List<Course> findAdd() {
        return courses;
    }
}
