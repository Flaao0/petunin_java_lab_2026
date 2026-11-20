package application.usecase;

import domain.model.Student;
import domain.repository.StudentRepository;

public class GetStudentByNameUseCase {
    private final StudentRepository studentRepository;

    public GetStudentByNameUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student execute(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Имя не может быть null");
        }
        Student student = studentRepository.findStudentByName(name);
        if (student == null) {
            throw new IllegalArgumentException("Студента с таким именем не найдено");
        }
        return student;
    }
}
