package course;

import java.util.List;

public class CreateCourseInfo {

    private final String title;
    private final String description;
    private final List<String> lessons;

    public CreateCourseInfo(String title, String description, List<String> lessons) {
        this.title = title;
        this.description = description;
        this.lessons = lessons;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getLessons() {
        return lessons;
    }
}
