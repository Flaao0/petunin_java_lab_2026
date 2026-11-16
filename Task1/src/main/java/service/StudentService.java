package service;

import entities.Student;
import repository.StudentRepositoryInMemoryImpl;

public class StudentService {

    private final StudentRepositoryInMemoryImpl studentRepository;

    public StudentService() {
        this.studentRepository = new StudentRepositoryInMemoryImpl();
    }

    public Student getStudentByName(String name) {
        if (name == null) throw new NullPointerException("Имя не может быть null");

        Student student = studentRepository.findStudentByName(name);

        if (student == null) throw new NullPointerException("Студента с таким именем не найдено");

        return student;
    }
}
