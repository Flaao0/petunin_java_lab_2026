package domain.repository;
import domain.model.Course;
import java.util.List;
public interface CourseRepository {
    List<Course> findAll();
}
