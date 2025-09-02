package repository;

import model.Grade;

import java.util.List;

public interface GradeRepository extends BaseRepository<Long, Grade> {
    List<Grade> findBySemester(String semester);

    Grade updateSemesterAndValue(Long id, String semester, Integer value);

}


