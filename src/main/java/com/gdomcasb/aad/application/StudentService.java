package com.gdomcasb.aad.application;

import com.gdomcasb.aad.model.Student;
import com.gdomcasb.aad.repository.ModuleRepository;
import com.gdomcasb.aad.repository.StudentJdbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService implements CustomService<Student> {

    private final StudentJdbcRepository studentRepository;
    private final ModuleRepository moduleRepository;

//    public StudentService(StudentRepository studentRepository) {
//        this.studentRepository = studentRepository;
//    }

    /**
     * @param entity
     * @return
     */
    @Override
    public boolean validate(Student entity) {
        return entity.getDni() > 0 && !entity.getName().isBlank();
    }

    public Student createStudent(final Student student) {
        if (validate(student)) {
            return studentRepository.create(student);
        }
        return null;
    }

    public Student updateStudent(final Student student) {
        if (validate(student)) {
            return studentRepository.update(student);
        }
        return null;
    }

    public void deleteStudent(final Student student) {
        if (validate(student)) {
            studentRepository.delete(student);
        }
    }
}
