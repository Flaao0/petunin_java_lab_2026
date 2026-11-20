package domain.model;

public class StudyPlan {

    private Student student;
    private Course course;

    public Course getCourse() {
        return course;
    }

    public void addCourse(Course course) {
        if (course != null) {
            this.course = course;
        } else throw new NullPointerException("Курс не может быть null");
    }

    public void setStudent(Student student) {
        if (student != null) {
            this.student = student;
        } else throw new NullPointerException("Нельзя установить null объект");
    }

    public Student getStudent() {
        return student;
    }

    @Override
    public String toString() {
        return "StudyPlan{" +
                "student=" + student +
                ", course=" + course +
                '}';
    }
}
