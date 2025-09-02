package service.impl;

import model.Grade;
import repository.GradeRepository;
import service.GradeService;

import java.util.List;
import java.util.stream.Collectors;

public class GradeServiceImpl extends BaseServiceImpl<Long, Grade, GradeRepository> implements GradeService {

    protected GradeRepository gradeRepository;

    public GradeServiceImpl(GradeRepository gradeRepository) {
        super(gradeRepository);
        this.gradeRepository = gradeRepository;
    }

    @Override
    public List<Grade> findBySemester(String semester) {
        return gradeRepository.findBySemester(semester);
    }

    @Override
    public Grade updateSemesterAndValue(Long id, String semester, Integer value) {
        if (id != null){
            return gradeRepository.updateSemesterAndValue(id, semester, value);
        }
        return null;
    }

    @Override
    public List<Grade> findGradeValueIsPassing() {
        return gradeRepository.findAll().stream()
                .filter(grade -> grade.getValue() >= 10 || grade.isPassing())
                .collect(Collectors.toList());
    }
}
