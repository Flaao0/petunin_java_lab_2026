package service;

import entities.Course;
import entities.Student;
import entities.StudyPlan;
import repository.StudyPlanRepositoryInMemoryImpl;

import java.util.List;

public class PlaceStudyPlanUseCase {

    private final StudentService studentService = new StudentService();
    private final CourseService courseService = new CourseService();
    private final StudyPlanService studyPlanService = new StudyPlanService(new StudyPlanRepositoryInMemoryImpl());

    public void createStudyPlan(Student student, Course course) {
        studyPlanService.createPlan(student, course);
    }

    public List<StudyPlan> getStudyPlanByStudent(String name) {
        return studyPlanService.getStudyPlanByStudent(name);
    }

    public List<Course> getALlCourses() {
        return courseService.getAllCourses();
    }

    public Student getStudentByName(String name) {
        return studentService.getStudentByName(name);
    }


}
