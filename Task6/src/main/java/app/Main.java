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

            courseApi.createCourse(new CreateCourseInfo("Java", "Основы программирования на Java",
                    List.of("Переменные", "Условия", "Циклы")));

            System.out.println("Список доступных курсов:");
            for (CourseInfo course : courseApi.getCourses()) {
                System.out.println(course);
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
