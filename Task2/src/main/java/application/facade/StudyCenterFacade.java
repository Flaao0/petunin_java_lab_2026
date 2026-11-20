package application.facade;

import application.usecase.CreateStudyPlanUseCase;
import application.usecase.GetAllCoursesUseCase;
import application.usecase.GetStudentByNameUseCase;
import application.usecase.GetStudentStudyPlansUseCase;
import domain.model.Course;
import domain.model.Student;
import domain.model.StudyPlan;
import java.util.List;

public class StudyCenterFacade {
    private final CreateStudyPlanUseCase createStudyPlan;
    private final GetAllCoursesUseCase getAllCourses;
    private final GetStudentStudyPlansUseCase getStudentStudyPlans;
    private final GetStudentByNameUseCase getStudentByName;

    public StudyCenterFacade(CreateStudyPlanUseCase createStudyPlan,
                             GetAllCoursesUseCase getAllCourses,
                             GetStudentStudyPlansUseCase getStudentStudyPlans,
                             GetStudentByNameUseCase getStudentByName) {
        this.createStudyPlan = createStudyPlan;
        this.getAllCourses = getAllCourses;
        this.getStudentStudyPlans = getStudentStudyPlans;
        this.getStudentByName = getStudentByName;
    }

    public void createStudyPlan(Student student, Course course) {
        createStudyPlan.execute(student, course);
    }

    public List<Course> getAllCourses() {
        return getAllCourses.execute();
    }

    public List<StudyPlan> getStudentStudyPlans(String name) {
        return getStudentStudyPlans.execute(name);
    }

    public Student getStudentByName(String name) {
        return getStudentByName.execute(name);
    }
}
