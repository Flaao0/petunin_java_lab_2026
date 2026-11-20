package config;

import application.facade.StudyCenterFacade;
import application.usecase.CreateStudyPlanUseCase;
import application.usecase.GetAllCoursesUseCase;
import application.usecase.GetStudentByNameUseCase;
import application.usecase.GetStudentStudyPlansUseCase;
import domain.repository.CourseRepository;
import domain.repository.StudentRepository;
import domain.repository.StudyPlanRepository;
import infrastructure.repository.db.StudyPlanRepositoryH2;
import infrastructure.repository.memory.CourseRepositoryInMemoryImpl;
import infrastructure.repository.memory.StudentRepositoryInMemoryImpl;
import presentation.console.ConsoleApplication;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ApplicationConfig implements AutoCloseable {
    private final Connection connection;

    public ApplicationConfig() {
        try {
            connection = DriverManager.getConnection("jdbc:h2:./study_center", "sa", "");
        } catch (SQLException e) {
            throw new IllegalStateException("Не удалось подключиться к H2", e);
        }
    }

    public ConsoleApplication build() {
        StudyPlanRepository studyPlanRepository = new StudyPlanRepositoryH2(connection);
        StudentRepository studentRepository = new StudentRepositoryInMemoryImpl();
        CourseRepository courseRepository = new CourseRepositoryInMemoryImpl();
        StudyCenterFacade facade = new StudyCenterFacade(
                new CreateStudyPlanUseCase(studyPlanRepository),
                new GetAllCoursesUseCase(courseRepository),
                new GetStudentStudyPlansUseCase(studyPlanRepository),
                new GetStudentByNameUseCase(studentRepository));
        return new ConsoleApplication(facade);
    }

    @Override
    public void close() {
        try {
            connection.close();
        } catch (SQLException e) {
            throw new IllegalStateException("Не удалось закрыть соединение с H2", e);
        }
    }
}
