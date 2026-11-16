package view;

import entities.Course;
import entities.Student;
import service.PlaceStudyPlanUseCase;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    private final PlaceStudyPlanUseCase placeStudyPlan = new PlaceStudyPlanUseCase();

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите своё имя:");
        String name = scanner.nextLine();

        Student current = placeStudyPlan.getStudentByName(name);

        while (true) {
            System.out.println("Список доступных курсов:");

            List<Course> courses = placeStudyPlan.getALlCourses();
            System.out.println(courses);

            System.out.println("Введите номер продукта, который хотите добавить");
            int courseNumber = scanner.nextInt();

            Course course = courses.get(courseNumber);
            placeStudyPlan.createStudyPlan(current, course);

            System.out.println("Ваши текущие курсы:");
            System.out.println(placeStudyPlan.getStudyPlanByStudent(name));
        }
    }
}
