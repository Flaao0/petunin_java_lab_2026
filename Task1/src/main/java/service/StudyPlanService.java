package service;

import entities.Course;
import entities.Student;
import entities.StudyPlan;
import repository.StudyPlanRepository;

import java.util.List;

public class StudyPlanService {

    private final StudyPlanRepository studyPlanRepository;

    public StudyPlanService(StudyPlanRepository studyPlanRepository) {
        this.studyPlanRepository = studyPlanRepository;
    }

    public void createPlan(Student student, Course course) {
        if (student == null) throw new NullPointerException();
        if (course == null) throw new NullPointerException();

        StudyPlan studyPlan = new StudyPlan();
        studyPlan.addCourse(course);
        studyPlan.setStudent(student);

        studyPlanRepository.save(studyPlan);
    }

    public List<StudyPlan> getStudyPlanByStudent(String name) {
        return studyPlanRepository.findAllByStudent_Name(name);
    }
}
