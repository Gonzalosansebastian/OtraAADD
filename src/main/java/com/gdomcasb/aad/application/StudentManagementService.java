package com.gdomcasb.aad.application;

import com.gdomcasb.aad.config.PostgresqlDriver;
import com.gdomcasb.aad.model.Enrollment;
import com.gdomcasb.aad.model.Module;
import com.gdomcasb.aad.model.Student;
import com.gdomcasb.aad.repository.EnrollmentRepository;
import com.gdomcasb.aad.repository.ModuleRepository;
import com.gdomcasb.aad.repository.StudentJdbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class StudentManagementService {

    private final StudentJdbcRepository studentRepository;
    private final ModuleRepository moduleRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final PostgresqlDriver postgresqlDriver;

//    public StudentService(StudentRepository studentRepository) {
//        this.studentRepository = studentRepository;
//    }


    public boolean validate(Student student) {
        return student != null
                && student.getName() != null && !student.getName().isBlank()
                && student.getNif() != null && !student.getNif().isBlank()
                && student.getEmail() != null && !student.getEmail().isBlank();
    }


    public Student createStudent(final Student student) {
        if (!validate(student)) {
            throw new IllegalArgumentException("Student data not valid");
        }

        // Comprobar si existe estudiante con mismo NIF
        Student existing = studentRepository.findAll().stream()
                .filter(s -> s.getNif().equalsIgnoreCase(student.getNif()))
                .findFirst()
                .orElse(null);

        if (existing != null) {
            // Si existe, devolver el existente
            return existing;
        }

        // No existe, insertar y devolver
        return studentRepository.insert(student);
    }

    public Module createModule(final Module module) {
        if (module == null || module.getCode() == null || module.getCode().isBlank()) {
            throw new IllegalArgumentException("Module code is required");
        }

        // Comprobar si existe módulo con mismo código
        Module existing = moduleRepository.findAll().stream()
                .filter(m -> m.getCode().equalsIgnoreCase(module.getCode()))
                .findFirst()
                .orElse(null);

        if (existing != null) {
            // Ya existe, devolver el existente
            return existing;
        }

        // No existe, insertar y devolver
        return moduleRepository.insert(module);
    }

    public Enrollment enrollStudentInModule(Integer studentId, Integer moduleId) {
        try {
            // Inicia transacción
            postgresqlDriver.beginTransaction();

            // ️Recupera y valida existencia
            Student student = studentRepository.findById(studentId);
            if (student == null) throw new IllegalArgumentException("Student not found: " + studentId);

            Module module = moduleRepository.findById(moduleId);
            if (module == null) throw new IllegalArgumentException("Module not found: " + moduleId);

            //Crea matrícula con fecha actual
            Enrollment enrollment = new Enrollment();
            enrollment.setStudentId(student.getId());
            enrollment.setModuleId(module.getId());
            enrollment.setDate(LocalDate.now());

            enrollmentRepository.createEnrollment(enrollment, java.util.List.of(module));

            //Commit
            postgresqlDriver.commit();

            return enrollment;

        } catch (Exception e) {
            // rollback en caso de error
            postgresqlDriver.rollback();
            throw new RuntimeException("Error enrolling student in module", e);
        }
    }

}
