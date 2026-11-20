package infrastructure.repository.memory;

import domain.model.Student;
import domain.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryInMemoryImpl implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public StudentRepositoryInMemoryImpl() {
        students.add(new Student("Влад", "11-412", 1));
        students.add(new Student("Данила", "11-412", 1));
        students.add(new Student("Степан", "11-401", 1));
        students.add(new Student("Алиса", "11-305", 1));
    }

    @Override
    public Student findStudentByName(String name) {
        for (Student student : students) {
            if (student.getName().equals(name)) {
                return student;
            }
        }
        return null;
    }
}
