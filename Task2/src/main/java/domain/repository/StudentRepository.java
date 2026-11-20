package domain.repository;
import domain.model.Student;
public interface StudentRepository {
    Student findStudentByName(String name);
}
