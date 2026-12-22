package app;

import config.ApplicationConfig;
import course.CourseApi;
import course.CourseInfo;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class)) {
            CourseApi courseApi = context.getBean(CourseApi.class);

            System.out.println("Список доступных курсов:");
            for (CourseInfo course : courseApi.getCourses()) {
                System.out.println(course);
            }
            System.out.println("Курс с id 2:");
            System.out.println(courseApi.getCourse(2));
            System.out.println(courseApi.getCourse(10));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
