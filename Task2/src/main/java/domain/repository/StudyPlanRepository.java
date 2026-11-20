package domain.repository;
import domain.model.StudyPlan;
import java.util.List;
public interface StudyPlanRepository {
    void save(StudyPlan studyPlan);
    List<StudyPlan> findAllByStudentName(String name);
}
