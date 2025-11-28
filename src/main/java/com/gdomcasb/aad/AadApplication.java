package com.gdomcasb.aad;

import com.gdomcasb.aad.application.StudentManagementService;
import com.gdomcasb.aad.model.Module;
import com.gdomcasb.aad.model.Student;
import com.gdomcasb.aad.repository.StudentJdbcRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;


@SpringBootApplication
@Slf4j
@RequiredArgsConstructor
public class AadApplication implements CommandLineRunner {

    private final StudentManagementService studentService;
    private final StudentJdbcRepository studentJdbcRepository;

    public static void main(String[] args) {
        SpringApplication.run(AadApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Código proporcionado por la instrucción
        Student miriam = new Student(null, "66280457T", "Miriam",
                "miriam@g.educaand.es", "DAW", List.of());
        Module programacion = new Module(null, "0478", "Programacion",
                250);
        miriam = studentService.createStudent(miriam);
        programacion =
                studentService.createModule(programacion);
        studentService.enrollStudentInModule(miriam.getId(),
                programacion.getId());
        studentJdbcRepository.delete(miriam.getId());
    }
}
