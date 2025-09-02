package repository;

import model.Student;

import java.util.List;

public interface StudentRepository extends BaseRepository<Long, Student> {
    List<Student> findByEmail(String email);

    Student updateNameAndEmail(Long id, String name, String email);
}
