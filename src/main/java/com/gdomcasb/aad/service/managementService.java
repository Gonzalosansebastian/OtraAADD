package com.gdomcasb.aad.service;

import com.gdomcasb.aad.model.Enrollment;
import com.gdomcasb.aad.model.Module;
import com.gdomcasb.aad.model.Student;
import com.gdomcasb.aad.repository.EnrollmentRepository;
import com.gdomcasb.aad.repository.ModuleRepository;
import com.gdomcasb.aad.repository.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class managementService {
    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final ModuleRepository moduleRepository;

    @Transactional
    public Student createStudent(Student miriam) {
        return studentRepository.save(miriam);
    }

    @Transactional
    public Module createModule(Module programacion) {
        return moduleRepository.save(programacion);
    }


    @Transactional
    public int countEnrollments(Long enrollmentId) {
        return enrollmentRepository.findAll().size();
    }

    @Transactional
    public Enrollment enrollStudentInModule(Long studentId, Long moduleId) {

    }
}
