package app;

import config.ApplicationConfig;
import course.CourseApi;
import course.CourseInfo;
import course.CreateCourseInfo;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class)) {
            CourseApi courseApi = context.getBean(CourseApi.class);

            courseApi.createCourse(new CreateCourseInfo("Математика", "Матрицы и системы линейных уравнений", "Гарипов"));
            courseApi.createCourse(new CreateCourseInfo("Java", "Классы и интерфейсы в Java", "Сидиков"));

            System.out.println("Список доступных курсов:");
            List<CourseInfo> courses = courseApi.getCourses();
            for (CourseInfo course : courses) {
                System.out.println(course);
            }
            Integer id = courses.getLast().getId();
            System.out.println("Курс с id " + id + ":");
            System.out.println(courseApi.getCourse(id));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
