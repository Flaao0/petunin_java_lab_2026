package course.internal.domain;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;
    private String description;

    @OneToMany(mappedBy = "course", cascade = CascadeType.PERSIST)
    @OrderBy("id")
    private Set<Lesson> lessons = new LinkedHashSet<>();

    public Course() {
    }

    public Course(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public void addLesson(String title) {
        lessons.add(new Lesson(title, this));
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

    public Set<Lesson> getLessons() {
        return lessons;
    }
}
