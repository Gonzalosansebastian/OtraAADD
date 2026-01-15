package com.gdomcasb.aad.service;

import com.gdomcasb.aad.model.Enrollment;
import com.gdomcasb.aad.model.Module;
import com.gdomcasb.aad.model.Student;
import com.gdomcasb.aad.repository.EnrollmentRepository;
import com.gdomcasb.aad.repository.ModuleRepository;
import com.gdomcasb.aad.repository.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@RequiredArgsConstructor
@Service
@Slf4j
public class ManagementService {
    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final ModuleRepository moduleRepository;

    @Transactional
    public Student createStudent(Student miriam) {
        log.info("Created student with NIF {}", miriam.getNif());
        return studentRepository.save(miriam);
    }

    @Transactional
    public Module createModule(Module programacion) {
        log.info("Created module with code {}", programacion.getCode());
        return moduleRepository.save(programacion);
    }


    @Transactional
    public int countEnrollments(Long studentId) {
        return (int) enrollmentRepository.countByStudentId(studentId);
    }

    @Transactional
    public Enrollment enrollStudentInModule(Long studentId, Long moduleId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found:"));

        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new RuntimeException("Module not found:"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setModule(module);
        enrollment.setEnrollmentDate(LocalDate.now());

        return enrollmentRepository.save(enrollment);
    }

}
