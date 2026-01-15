package com.gdomcasb.aad;

import com.gdomcasb.aad.model.Enrollment;
import com.gdomcasb.aad.model.Module;
import com.gdomcasb.aad.model.Profile;
import com.gdomcasb.aad.model.Student;
import com.gdomcasb.aad.repository.StudentRepository;
import com.gdomcasb.aad.service.managementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;


@SpringBootApplication
@Slf4j
@RequiredArgsConstructor
public class AadApplication implements CommandLineRunner {

    private final managementService managementService;
    private final StudentRepository studentRepository;

    public static void main(String[] args) {
        SpringApplication.run(AadApplication.class, args);
    }


    @Override
    @Transactional
    public void run(String... args) throws Exception {
        Profile perfil = new Profile();
        perfil.setAddress("Calle Falsa 123");
        perfil.setPhone("600112233");
        Student miriam = new Student();
        miriam.setNif("66280457T");
        miriam.setName("Miriam");
        miriam.setEmail("miriam@g.educaand.es");
        miriam.setCourse("DAW");
        miriam.setProfile(perfil);
        Module programacion = new Module();
        programacion.setCode("0485");
        programacion.setName("Programación");
        programacion.setHours(250);
        miriam = managementService.createStudent(miriam);
        log.info("Alumno creado: {}", miriam);
        programacion = managementService.createModule(programacion);
        log.info("Módulo creado: {}", programacion);
        Enrollment enrollment = managementService.enrollStudentInModule(miriam.getStudentId(),
                programacion.getModuleId());
        log.info("Matrícula realizada: {}", enrollment);
        int countEnrollments = managementService.countEnrollments(miriam.getStudentId());
        log.info("{} módulos matriculados para el alumno {}", countEnrollments, miriam.getName());
        miriam = studentRepository.findByNif(miriam.getNif()).orElseThrow(() -> new
                RuntimeException("Alumno no encontrado"));
        log.info("Alumno recuperado: {}", miriam);
// studentRepository.delete(miriam);
// log.info("Alumno {} eliminado", miriam.getName());
// throw new RuntimeException("Forzando rollback de la transacción");
    }
}
