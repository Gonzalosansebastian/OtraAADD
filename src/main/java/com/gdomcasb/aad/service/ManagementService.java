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
    public Student createStudent(Student student) {
        log.info("START createStudent | NIF={}", student.getNif());

        Student savedStudent = studentRepository.save(student);

        log.info("END createStudent | id={}", savedStudent.getId());
        return savedStudent;
    }

    @Transactional
    public Module createModule(Module programacion) {
        log.info("Created module with code {}", programacion.getCode());
        return moduleRepository.save(programacion);
    }


    @Transactional
    public int countEnrollments(Long studentId) {
        log.info("START countEnrollments | studentId={}", studentId);
        int count = (int) enrollmentRepository.countByStudentId(studentId);
        log.info("END countEnrollments | studentId={} | total={}", studentId, count);
        return count;
    }

    @Transactional
    public Enrollment enrollStudentInModule(Long studentId, Long moduleId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> {
                    log.error("Student NOT FOUND | studentId={}", studentId);
                    return new RuntimeException("Student not found: " + studentId);
                });

        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> {
                    log.error("Module NOT FOUND | moduleId={}", moduleId);
                    return new RuntimeException("Module not found: " + moduleId);
                });

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setModule(module);
        enrollment.setEnrollmentDate(LocalDate.now());

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        log.info(
                "END enrollStudentInModule | enrollmentId={} studentId={} moduleId={}",
                savedEnrollment.getId(),
                studentId,
                moduleId
        );

        return savedEnrollment;
    }

}
