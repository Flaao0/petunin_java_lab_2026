package course;

import java.util.List;

public class CourseInfo {

    private final Integer id;
    private final String title;
    private final String description;
    private final List<String> lessons;

    public CourseInfo(Integer id, String title, String description, List<String> lessons) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.lessons = lessons;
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

    public List<String> getLessons() {
        return lessons;
    }

    @Override
    public String toString() {
        return "CourseInfo{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", lessons=" + lessons +
                '}';
    }
}
