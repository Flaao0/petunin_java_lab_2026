package presentation.console;

import application.facade.StudyCenterFacade;
import domain.model.Course;
import domain.model.Student;
import java.util.List;
import java.util.Scanner;

public class ConsoleApplication {
    private final StudyCenterFacade studyCenterFacade;

    public ConsoleApplication(StudyCenterFacade studyCenterFacade) {
        this.studyCenterFacade = studyCenterFacade;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите своё имя:");
        if (!scanner.hasNextLine()) {
            return;
        }
        Student current = studyCenterFacade.getStudentByName(scanner.nextLine());
        System.out.println("Ваши текущие курсы:");
        System.out.println(studyCenterFacade.getStudentStudyPlans(current.getName()));

        while (true) {
            System.out.println("Список доступных курсов:");
            List<Course> courses = studyCenterFacade.getAllCourses();
            for (int i = 0; i < courses.size(); i++) {
                System.out.println(i + ": " + courses.get(i));
            }
            System.out.println("Введите номер курса, который хотите добавить (-1 — выход):");
            if (!scanner.hasNextLine()) {
                return;
            }
            int courseNumber;
            try {
                courseNumber = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
                continue;
            }
            if (courseNumber == -1) {
                return;
            }
            if (courseNumber < 0 || courseNumber >= courses.size()) {
                System.out.println("Курса с таким номером нет.");
                continue;
            }
            studyCenterFacade.createStudyPlan(current, courses.get(courseNumber));
            System.out.println("Ваши текущие курсы:");
            System.out.println(studyCenterFacade.getStudentStudyPlans(current.getName()));
        }
    }
}
