package repository;

import entities.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryInMemoryImpl {

    private final List<Student> students = new ArrayList<>();

    public StudentRepositoryInMemoryImpl() {
        students.add(new Student("Влад", "11-412", 1));
        students.add(new Student("Данила", "11-412", 1));
        students.add(new Student("Степан", "11-401", 1));
        students.add(new Student("Алиса", "11-305", 1));
    }

    public Student findStudentByName(String name) {
        for (Student student : students) {
            if (student.getName().equals(name)) {
                return student;
            }
        }
        return null;
    }
}
