package course.internal.notifiers;

import course.internal.domain.Course;
import org.springframework.stereotype.Component;

@Component
public class EmailNotifier implements CourseNotifier {
    @Override
    public void sendNotification(Course course) {
        System.out.println("Уведомление по Email: запрошена информация о курсе " + course.getTitle());
    }
}
