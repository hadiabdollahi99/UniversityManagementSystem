package service;

import model.Student;

import java.util.List;

public interface StudentService extends BaseService<Long, Student> {

    List<Student> findByEmail(String email);

    Student updateNameAndEmail(Long id, String name, String email);
}
