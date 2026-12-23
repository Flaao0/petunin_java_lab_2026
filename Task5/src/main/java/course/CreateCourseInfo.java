package course;

public class CreateCourseInfo {

    private final String title;
    private final String description;
    private final String teacher;

    public CreateCourseInfo(String title, String description, String teacher) {
        this.title = title;
        this.description = description;
        this.teacher = teacher;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getTeacher() {
        return teacher;
    }
}
