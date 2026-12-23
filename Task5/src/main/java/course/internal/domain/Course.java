package course.internal.domain;

public class Course {

    private final Integer id;
    private final String title;
    private final String description;
    private final String teacher;

    public Course(Integer id, String title, String description, String teacher) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.teacher = teacher;
    }

    public Course(String title, String description, String teacher) {
        this(null, title, description, teacher);
    }

    public Integer getId() {
        return id;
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

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", teacher='" + teacher + '\'' +
                '}';
    }
}
