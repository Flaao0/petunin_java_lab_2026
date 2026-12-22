package course.internal.notifiers;

import course.internal.domain.Course;

public interface CourseNotifier {
    void sendNotification(Course course);
}
