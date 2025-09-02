package service;

import model.Grade;

import java.util.List;

public interface GradeService extends BaseService<Long, Grade> {
    List<Grade> findBySemester(String semester);

    Grade updateSemesterAndValue(Long id, String semester, Integer value);

    List<Grade> findGradeValueIsPassing();
}
