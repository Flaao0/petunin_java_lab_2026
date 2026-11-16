package repository;

import entities.StudyPlan;

import java.util.ArrayList;
import java.util.List;

public class StudyPlanRepositoryInMemoryImpl implements StudyPlanRepository {

    private final List<StudyPlan> studyPlans = new ArrayList<>();

    public StudyPlanRepositoryInMemoryImpl() {

    }

    @Override
    public void save(StudyPlan studyPlan) {
        if (studyPlan == null) throw new NullPointerException("Учебный план не может быть null");
        studyPlans.add(studyPlan);
    }

    @Override
    public List<StudyPlan> findAllByStudent_Name(String name) {
        List<StudyPlan> planOfStudent = new ArrayList<>();

        for (StudyPlan studyPlan : studyPlans) {
            if (studyPlan.getStudent().getName().equals(name)) {
                planOfStudent.add(studyPlan);
            }
        }

        return planOfStudent;
    }
}
