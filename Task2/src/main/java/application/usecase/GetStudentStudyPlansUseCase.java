package application.usecase;

import domain.model.StudyPlan;
import domain.repository.StudyPlanRepository;
import java.util.List;

public class GetStudentStudyPlansUseCase {
    private final StudyPlanRepository studyPlanRepository;

    public GetStudentStudyPlansUseCase(StudyPlanRepository studyPlanRepository) {
        this.studyPlanRepository = studyPlanRepository;
    }

    public List<StudyPlan> execute(String name) {
        return studyPlanRepository.findAllByStudentName(name);
    }
}
