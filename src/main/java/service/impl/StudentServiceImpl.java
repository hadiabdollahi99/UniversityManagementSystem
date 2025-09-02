package service.impl;

import exception.DuplicateEmailException;
import model.Student;
import repository.StudentRepository;
import service.StudentService;

import java.util.List;

public class StudentServiceImpl extends BaseServiceImpl<Long, Student, StudentRepository> implements StudentService {
    protected StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        super(studentRepository);
        this.studentRepository = studentRepository;
    }


    @Override
    public Student saveOrUpdate(Student student) {
        List<Student> foundedStudent = studentRepository.findByEmail(student.getEmail());
        if (!foundedStudent.isEmpty()) {
            throw new DuplicateEmailException("This email address already exists");
        }
        return studentRepository.saveOrUpdate(student);
    }

    @Override
    public List<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    @Override
    public Student updateNameAndEmail(Long id, String name, String email) {
        if (id != null) {
            return studentRepository.updateNameAndEmail(id, name, email);
        }
        return null;
    }
}

