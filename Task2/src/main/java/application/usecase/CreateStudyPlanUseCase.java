package application.usecase;

import domain.model.Course;
import domain.model.Student;
import domain.model.StudyPlan;
import domain.repository.StudyPlanRepository;

public class CreateStudyPlanUseCase {
    private final StudyPlanRepository studyPlanRepository;

    public CreateStudyPlanUseCase(StudyPlanRepository studyPlanRepository) {
        this.studyPlanRepository = studyPlanRepository;
    }

    public void execute(Student student, Course course) {
        if (student == null) {
            throw new IllegalArgumentException("Студент не может быть null");
        }
        if (course == null) {
            throw new IllegalArgumentException("Курс не может быть null");
        }
        StudyPlan studyPlan = new StudyPlan();
        studyPlan.setStudent(student);
        studyPlan.addCourse(course);
        studyPlanRepository.save(studyPlan);
    }
}
